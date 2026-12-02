package com.jikeweilai.bank.controller;

import com.jikeweilai.bank.dto.AccountDTO;
import com.jikeweilai.bank.entity.Account;
import com.jikeweilai.bank.entity.Tran;
import com.jikeweilai.bank.service.AccountService;
import com.jikeweilai.bank.service.impl.AccountServiceImpl;
import com.jikeweilai.bank.vo.AccountVO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/transfer")
public class AccountController extends HttpServlet {
    private AccountService accountService = new AccountServiceImpl();
    private static final Logger logger = LoggerFactory.getLogger(AccountController.class);
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //接受表单提交的数据，封装DTO
        String fromAccount = request.getParameter("fromAccount");
        String toAccount = request.getParameter("toAccount");
        BigDecimal amount = new BigDecimal(request.getParameter("amount"));
        AccountDTO accountDTO = new AccountDTO(fromAccount, toAccount, amount);
        logger.info("转账请求参数：转出账号{}，转入账号{}，转账金额{}",fromAccount,toAccount,amount);
        //调用service完成转账
        Tran tran = accountService.transfer(accountDTO);
        //封装VO对象
        AccountVO accountVO = new AccountVO();
        accountVO.setAmount(amount);
        accountVO.setFromActNo("****"+fromAccount.substring(fromAccount.length()-4));
        accountVO.setToActNo("****"+toAccount.substring(toAccount.length()-4));
        accountVO.setTranNo(tran.getTranNo());
        LocalDateTime localDateTime = tran.getTranTime();
        String tranTime = localDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        accountVO.setTranTime(tranTime);
        //将VO存储到请求域对象中
        request.setAttribute("accountVO",accountVO);
        //转发到成功页面
        request.setAttribute("template","success");
        request.getRequestDispatcher("/view").forward(request,response);
    }
}


























