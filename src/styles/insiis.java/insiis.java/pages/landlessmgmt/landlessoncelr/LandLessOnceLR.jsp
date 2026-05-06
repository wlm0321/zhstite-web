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
	<script type="text/javascript" src="LandLessOnceLR.js"></script> 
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
		  action="/com/insigma/siis/local/module/landlessmgmt/landlessoncelr/SaveAction.do?method=save"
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
							<odin:numberEdit property="bzdbzgrtc" label="被征地保障个人及统筹账户余额" 
								readonly="true" required="true" value="0"   size="15"/>
							<odin:numberEdit property="czbt" label="其中财政补贴" maxlength="50"
								 required="true" value="0" onchange="bzdbzgrtcsum()" size="15"/>
							<odin:numberEdit property="jtcz_0" label="其中个人、集体出资额" required="true"
								 value="0"  onchange="bzdbzgrtcsum()" size="15"/>
						</tr>
						<tr>
							<odin:numberEdit property="ycxtcbc" label="一次性统筹补差金额" required="true"
								readonly="true" value="0"    size="15"/>
							<odin:numberEdit property="sbjfbz" label="其中社保缴费补助" required="true" value="0" onchange="bzdbzgrtcsum()" size="15"/>
							<odin:numberEdit property="jtcz_1" label="其中个人、集体出资额" required="true"
								value="0"  onchange="bzdbzgrtcsum()" size="15"/>
								
						 
						</tr>    
				</table> 
				</div>
				<div id ="qtl">
				<table id="myform2" >
						<odin:tabLayOut /> 
						<tr>
							<odin:numberEdit property="ycxtc" label="一次性统筹金额" 
								readonly="true" required="true" value="0"   size="15"/>
							<odin:numberEdit property="sbjfbzje" label="社保缴费 补助" maxlength="50"
								 required="true" value="0" onchange="bzdbzgrtcsum1()" size="15"/>
							<odin:numberEdit property="jtcz_3" label="个人、集体出资额" required="true"
								 value="0"  onchange="bzdbzgrtcsum1()" size="15"/>
						</tr> 
						<tr> 
						<odin:numberEdit property="ylqsbjf" label="已领取社保缴费金额" required="true"
								value="0"  onchange="bzdbzgrtcsum1()" size="15"/>
								</tr>
					
				</table> 
				</div>
				
				
				
				</odin:groupBox>  
		
		
	</odin:form>
	
	
</odin:base>
</body>
</html>

