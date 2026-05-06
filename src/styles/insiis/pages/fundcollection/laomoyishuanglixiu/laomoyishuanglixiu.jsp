<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>劳模、遗孀、离休移交费用测算</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="laomoyishuanglixiu.js"></script>

</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/landpayment/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<tags:ShortcutKey/>	
	<tags:SysParam/>	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
		<odin:hidden property="eac001"/>
		<odin:hidden property="aae135"/>
		<odin:hidden property="aac001"/>
	<odin:groupBox title="查询条件">
				<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
					<tr>
					   <odin:textEdit property="aac003" label="姓名"  readonly="true"></odin:textEdit>
					   <odin:select property="eaz133" label="汇总方式" codeType="EAZ133"    required="true"></odin:select>
					</tr>
					<tr>
						<odin:select property="aab033" label="征收方式" editor="false" data="['2','税务征收'],['3','经办机构自收']" required="true" onchange="setAab033"/>
						<odin:select property="eaa035" label="缴费方式" codeType="EAA035"  readonly="true" required="true"></odin:select>	
					</tr>
					
					

				</table>
	</odin:groupBox>

	
	
	<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>	
<odin:editgrid property="grid"  topBarId="myToolBar1"  title="" width="780" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="eac070"/> 
  <odin:gridDataCol name="aic162"/>
  <odin:gridDataCol name="aae002"/>
  <odin:gridDataCol name="aic001"/>
   <odin:gridDataCol name="aic002"/>
   <odin:gridDataCol name="aic010"/> 
   <odin:gridDataCol name="aic003"/>
   <odin:gridDataCol name="aic011" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="人员id" dataIndex="aac001" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="享受待遇状态" width="60" dataIndex="eac070"  editor="select" codeType="EAC070" edited="false"/>
  <odin:gridColumn  header="退休时间"  dataIndex="aic162" width="80" edited="false"/>
  <odin:gridColumn  header="移交年月"  dataIndex="aae002" width="80" edited="false"/>
  <odin:gridEditColumn  header="养老缴费月数"  dataIndex="aic001" width="80" editor="text" edited="true"/>
  <odin:gridEditColumn  header="至75周岁月数" dataIndex="aic002" width="80" editor="text" edited="true" />
  <odin:gridEditColumn  header="补75周岁金额" dataIndex="aic010" width="80" editor="text" edited="true" />
  <odin:gridEditColumn  header="补年限月数" dataIndex="aic003" width="80" editor="text" edited="true" />
  <odin:gridEditColumn  header="补年限金额" dataIndex="aic011" width="80" editor="text" edited="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
	
	
	
	
</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	odin.setSelectValue('ybbj', "0");
	odin.setSelectValue('aab033', "3");
	odin.setSelectValue('eaz133', "2");
	setAab033();
	 document.all.aaa115.value='8';
	 document.all.aaa121.value='A21006';
});
</script>
</body>
</html>
<tags:SysParam/>


