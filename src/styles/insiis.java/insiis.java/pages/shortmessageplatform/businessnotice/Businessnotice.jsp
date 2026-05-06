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
<script type="text/javascript" src="Businessnotice.js"></script>


</head>

<body>
<odin:base>
<odin:form
		action="/com/insigma/siis/local/module/shortmessageplatform/businessnotice/SaveAction.do?method=save"
		method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="发送(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/>
<odin:groupBox title="批量检索条件" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	
		   	
				<tr> 
					<odin:select property="eac070" label="享受待遇状态" codeType="eac070" />
		    		<odin:select property="aac008" label="人员参保状态" codeType="aac008" />
		    		<odin:select property="aae140" label="险种" codeType="aae140" />
		   		</tr>
		   		
		   		<tr>
		   		   <odin:select property="aac031" label="个人缴费状态" codeType="aac031" />
		   		</tr>
		   </table>
		</odin:groupBox>
	
	
		<table width="100%">
			<tr>
				<td><odin:groupBox title="业务通知内容">
					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut />

						<tr>
							<odin:textEdit property="fbdw" label="发布单位：" required="true"
								value="义乌人劳社保局" readonly="true" />
							<odin:textEdit property="sourceaddr" label="发布专用号码："
								required="true" value="106573079933" readonly="true" />
							
						</tr>
					
						<tr>
							<odin:textarea property="aae013" label="业务内容：" rows="8" 
								colspan="6" value="" cols="125" onchange="aae013change()" />
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
			<odin:hidden property="content"/>
		</table>
	</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl />

