<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
</head>
<body>
<odin:base>
	<script type="text/javascript" src="Cxshbtffbzd.js"></script> 
	<script type="text/javascript" src="<%=request.getContextPath()%>/js/callReportPrint.js"></script>
	<tags:ShortcutKey />
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear"
			iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
 	 <tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />  
	 <odin:form    
		  action="/com/insigma/siis/local/module/landlessmgmt/cxshbtffbzd/SaveAction.do?method=save"
		  method="post">    
		   
		<table width="100%">
			<tr>
				<td><odin:groupBox title="城乡生活补贴">
					<table id="myform3" >
						<odin:tabLayOut />
						<tr>
							<odin:textEdit property="bac150" label="被征地人员划分类型" 
								readonly="true" /> 
						    <odin:textEdit property="eaa082" label="征地开始时间" 
								readonly="true" /> 
							<odin:textEdit property="eaa083" label="征地结束时间" 
								readonly="true" />  
						</tr>
						<tr>
							<odin:numberEdit property="eic112" label="城乡生活补贴" 
								readonly="true" required="true"/> 
						    <odin:numberEdit property="aae041" label="发放开始时间" 
								readonly="false" required="true" onchange="aae041_change()"/> 
					        <odin:numberEdit property="aae042" label="发放结束时间" 
								readonly="true" required="true"/> 
						</tr>
						<tr>
							<odin:numberEdit property="bfys" label="补发月数" 
								readonly="false" /> 
						    <odin:numberEdit property="bfje" label="补发金额" 
								readonly="false" />  
						</tr> 
						<tr>
						<odin:hidden property="aaz159" />
						<odin:hidden property="aaz001" /> 
						<odin:hidden property="aaz289" /> 
						<odin:hidden property="aaz157" /> 
						<odin:hidden property="aac001"/>
						<odin:hidden property="aae135"/>
						<odin:hidden property="aac003"/>
						</tr>
						 
				</table> 
				</odin:groupBox>
				</td>
			</tr>
			
		</table>   
			 <odin:groupBox title="发放方式"> 
				<table id="myform1" >
						<odin:tabLayOut />  
						<tr>
							<odin:select property="aae145" label="发放方式" 
								codeType="AAE145" required="true"  />
							<odin:textEdit property="eac149" label="社会保障卡" maxlength="50"
								readonly="true"  />
							<odin:select property="aae008" label="银行类别" 
								codeType="AAE008"  />
						</tr>
						<tr> 
							<odin:textEdit property="aae010" label="银行账号"/> 
							<odin:textEdit property="aae009" label="账户名" /> 
						</tr>    
						<tr> <odin:hidden property="aae008_hh" 
								  />
							<odin:hidden property="khmc"  /> </tr>
				</table>  
				</odin:groupBox>  
</odin:form>   
</odin:base>
</body>
</html>

