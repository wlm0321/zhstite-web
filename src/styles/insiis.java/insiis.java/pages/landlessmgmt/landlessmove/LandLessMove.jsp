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
	<script type="text/javascript" src="LandLessMove.js"></script> 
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
		  action="/com/insigma/siis/local/module/landlessmgmt/landlessmove/SaveAction.do?method=save"
		  method="post"> 
		   
		<table width="100%">
			<tr>
				<td><odin:groupBox title="人员基本信息">
					<table id="myform3" >
						<odin:tabLayOut />
						<tr>
							<odin:textEdit property="bac150" label="征地人员划分类型" 
								readonly="true" required="true" disabled="true"/>
						    <odin:textEdit property="eaa082" label="征地开始时间" 
								readonly="true" /> 
							<odin:textEdit property="eaa083" label="征地结束时间" 
								readonly="true" /> 
						</tr>
						
						<tr>
							<odin:textEdit property="grzhye" label="本地提取职保金额" 
								readonly="false" required="true" onchange="bzdbzgrtcsum()"/>
						    <odin:textEdit property="jfys" label="本地提取计发月数" 
								readonly="false" onchange="bzdbzgrtcsum()"/> 
							<odin:textEdit property="zbys" label="本地提取已领取职工待遇月数" 
								readonly="false" onchange="bzdbzgrtcsum()"/> 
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
		
			 <odin:groupBox title="一次性筹资">
				    <div id ="fl1">
					<table id="myform1" >
						<odin:tabLayOut />  
						<tr>
							<odin:numberEdit property="zbje" label="职保金额" 
								readonly="false" required="true" value="0"   size="15"/>
							<odin:dateEdit property="aae079" label="到账时间" 
								 required="true" format="Ymd" size="15"/> 
						</tr>
				</table> 
				</div>  
				</odin:groupBox>  
		
		
	</odin:form>
	
	
</odin:base>
</body>
</html>

