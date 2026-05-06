<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>221文件土征补缴申请</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="landpayment.js"></script>
<script type="text/javascript" src="checkAac001Ac45Stub.js"></script>
<script type="text/javascript" src="checkAac001Stub.js"></script>
<script type="text/javascript" src="checkAc38InfoStub.js"></script>
<script type="text/javascript" src="checkAaz001Stub.js"></script>
<script type="text/javascript" src="checkPersonInsureInfoStub.js"></script>
<script type="text/javascript" src="nongbaoStub.js"></script>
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
	

	
	<table width="100%">
		<tr>
			<td><odin:groupBox title="查询条件">
				<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
					<tr>
					   <odin:textEdit property="aac003" label="姓名"  readonly="true"></odin:textEdit>
					   <odin:select property="eaz133" label="汇总方式" codeType="EAZ133"    required="true"></odin:select>
					   <odin:select property="aae001" label="缴费年度" editor="false" data="['2020','2020'],['2021','2021']" required="true" onchange="compute"/>
					</tr>
					<tr>
						<odin:select property="aab033" label="征收方式" editor="false" data="['2','税务征收'],['3','经办机构自收']" required="true" onchange="setAab033"/>
						<odin:select property="eaa035" label="缴费方式" codeType="EAA035"  readonly="true" required="true"></odin:select>	
					</tr>
					<tr>
					
					<td colspan="6">						
						<table>
							<tr>
								<odin:textEdit property="eaz036" label="&nbsp&nbsp&nbsp&nbsp起止年月"  size="20" value="200410"  readonly="true"/>
								<td nowrap>--</td>
								<odin:textEdit property="eaz037"  size="20" value="201909" readonly="true"/>
							
							    <odin:select property="ybbj" label="是否补缴医保" editor="false" data="['1','是'],['0','否']" required="true" onchange="setYbbj" />
							</tr>
						</table>
						</td>
					</tr>
					<odin:hidden property="eac001"/>
					<odin:hidden property="aae135"/>
					<odin:hidden property="aaa121"/>
					<odin:hidden property="aic008"/>
					<odin:hidden property="aac001"/>
					<odin:hidden property="aaa115"/>
					<odin:hidden property="aaa116"/>
					<odin:hidden property="grid_aaz157"/>
					<odin:hidden property="grid_aaz159"/>
					<odin:hidden property="grid_aae140"/>
					<odin:hidden property="grid_ezd001"/>
					<odin:hidden property="grid_aic020"/>
					<odin:hidden property="grid_eaa048"/>
					<odin:hidden property="grid_aaz289"/>
					<odin:hidden property="grid_aab033"/>
				</table>
			</odin:groupBox></td>
		</tr>
	</table>
	
	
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
	odin.setSelectValue('ybbj', "1");
	odin.setSelectValue('aab033', "3");
	odin.setSelectValue('eaz133', "2");
	odin.setSelectValue('aae001', "2021");
	setAab033();
	 document.all.aaa115.value='8';
	 document.all.aaa121.value='A21006';
});
</script>
</body>
</html>
<tags:SysParam/>


