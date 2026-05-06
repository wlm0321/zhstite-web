<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="retriveInfoStub.js"></script>
<script type="text/javascript" src="RemainOncePay.js"></script>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业剩余待遇一次性支付</title>


<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

		<br><table><tr><td height="8"></td></tr></table>
		<tags:BasicEmpInfo onPersonSelected="retrivePayInfo"/>
		<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/remainoncepay/SaveAction.do?method=save" method="post">
		
		
		<tags:ShortcutKey/>
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="保存(<U>S</U>)" isLast="true" handler="save" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>

		<odin:hidden property="aac001" />
		<odin:hidden property="ejc001" />
		<table border="0" align="center" width="100%" cellpadding="0" cellspacing="0">
			<tr>
				<td><odin:groupBox title="待遇核定信息">
					<table border="0" align="center" width="100%" cellpadding="0" cellspacing="0">
						<odin:tabLayOut />

						<tr>
							<odin:hidden property="aaz001"/>
							<odin:textEdit property="ajc151" label="失业金标准" readonly="true" />
							<odin:textEdit property="ajc076" label="医疗补助金" readonly="true" />
							<td>
								<table>
									<tr>
										<odin:dateEdit property="eae007" label="领取起止年月" readonly="true" format="Ym" width="100"/>
										<odin:dateEdit property="eae008" label="-" readonly="true" format="Ym" width="100"/>									
									</tr>
								</table>
							</td>

						</tr>
						<tr>
							<odin:textEdit property="ejc011" label="剩余月数" readonly="true" />
							<odin:textEdit property="eac046" label="支付总额" readonly="true" />
							<td></td>
							<td></td>
						</tr>	
											
						<tr>
							
							<odin:textEdit property="aae013" colspan="4" label="备注" width="388"/>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>

		</table>
		<odin:groupBox title="支付信息">
			<table border="0" id="myform6" align="center" width="100%"  cellpadding="0" cellspacing="0"> 
				<odin:tabLayOut/>
				 <tr>
			   	 <td colspan="6">
			   	 	<table>			   	 	
			   	 	<odin:tabLayOut></odin:tabLayOut>
			   	 	  <tr>
					  <odin:select property="aae145"  codeType="aae145" label="&nbsp&nbsp&nbsp支付方式" required="true" value="2" onchange="divChange" filter="aaa102 in ('0','1','2','3','4')"/>
					  <td></td><td></td> 
					  <td></td><td></td>
					  </tr>			   	 	
					  </table>				
			   	 	<table id="div_table" style="display:none">			   	 	
			   	 	<odin:tabLayOut></odin:tabLayOut>
					<tr>
				 		<odin:select property="aae008" codeType="aae008" label="&nbsp&nbsp&nbsp&nbsp发放银行" size="24"/>
			   	 		<odin:textEdit property="aae010" label="银行账号"/>
			   	 		<td ></td><td ></td>
					</tr>
			   	 	 </table>
			   	 	 <table id="div_table2" style="display:none">
			   	 	 <odin:tabLayOut></odin:tabLayOut>
			   	 	 <tr >
				 		<odin:textEdit property="eaz049" label="开户银行名称"/>
			   	 		<odin:textEdit property="aae009" label="开户名"/>
			   	 		<td ></td><td ></td> 
					</tr>
			   	 	 </table>
					 <table id="div_table1" style="display:none">
					 <odin:tabLayOut></odin:tabLayOut>
					<tr >	
			   		<odin:textEdit property="eac014" label="&nbsp&nbsp收款人姓名" />	
			   		<odin:textEdit property="eac016" label="邮政编码" />	   		
				   	<odin:textEdit property="eac015" label="联系地址" />
			   		</tr>
					 </table>
					 <table id="div_table3" style="display:none">
					 <odin:tabLayOut></odin:tabLayOut>
					<tr >
			   	 	<odin:select property="eae021" label="与参保人关系" codeType="eae021" size="24"/>
			   	 	<odin:textEdit property="aae133" label="领取人姓名"/>
			   	 	<odin:textEdit property="aae136" label="领取人证件号码" /> 
			   	 	</tr>
					 </table>
			   	 </td>
			   	</tr>
			 </table>
		</odin:groupBox> 
	</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

