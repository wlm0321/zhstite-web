<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居民医保暂停（终止）</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<script type="text/javascript" src="personPause.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
<script type="text/javascript" src="getPersonInsuranceStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/personpause/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="eac061s"/><!-- 暂停年月 -->
<odin:hidden property="aae035"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="eac001"/>
<odin:groupBox title="单位信息">
				<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				   	  <odin:select property="eac177" label="停保年度" value='2020' codeType="EAC177" required="true"></odin:select>
	                  <odin:select property="eac136" label="停缴原因" codeType="EAC136" filter="(aaa102 in ('01','02','03','04','05','06','08','09','10','11','12','13','14','15'))" required="true" onchange="checkyuany"></odin:select>
				   </tr>
				   <tr>
	  			 	  <odin:dateEdit property="eac178" label="停缴开始时间" format="Ym"  readonly="false" onchange="checkaae035()" />
	  			 	  <odin:dateEdit property="eac179" label="死亡时间" format="Ymd"  readonly="true" onchange="checkaae035()"/>
	 		       </tr>			    		   			    		   
				</table>
</odin:groupBox>
</odin:form>
<script>
Ext.onReady(function(){
		time();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

