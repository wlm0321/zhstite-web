<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<script type="text/javascript" src="PrintRetireespayroll.js"></script>
<script type="text/javascript" src="canEnjoyFixBenefitStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>打印离休人员工资单</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="checkEnterbenefitConfirm" />
<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:buttonForToolBar text="新养老待遇证明打印(<U>P</U>)" handler="print1" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar isLast="true"  text="打印(<U>P</U>)" handler="print" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	<odin:groupBox >
   				<table width="100%"  cellpadding="0" cellspacing="0" >
<tr>
	<td>
		<odin:dateEdit property="start" label="开始时间" format="Y-m"    size="18" onchange="doChangeDate(this)"/> 
		<odin:dateEdit property="end" label="结束时间" format="Y-m"    size="18" onchange="doChangeDate(this)"/> 
		<odin:select property="yn" label="是否包括补发" data="['0','否'],['1','是']" value="0"/>
		<odin:textEdit  property="money" label="发放金额"    size="18" />       
	</td>
</tr>

</table>
</odin:groupBox>
<odin:hidden property="aic161"/>
<tags:SysParam/>
	<table width="100%">
			<tr>
				<td width="800" align="left" valign="top">
					<div id="grid1"></div>
				</td>			
			</tr>
		</table>
<odin:gridSelectColJs name="eae005" codeType="eae005" ></odin:gridSelectColJs>
<odin:grid property="project" applyTo="grid1" counting="true" grouping="true" groupCol="hz" title="待遇信息" width="770" height="420">
<odin:gridDataModel>
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" />  
  <odin:gridDataCol name="hz" /> 
  <odin:gridDataCol name="aae041" />
  <odin:gridDataCol name="aae042" />
  <odin:gridDataCol name="aae019" />
  <odin:gridDataCol name="eae005" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="项目代码" dataIndex="aaa036" width="80" edited="false"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="170" edited="false"/>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true" edited="false"/>
  <odin:gridColumn  header="待遇享受开始年月" dataIndex="aae041" width="120" edited="false"/>
  <odin:gridColumn  header="待遇享受结束年月" dataIndex="aae042" width="120" edited="false"/>
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender" width="80" />
  <odin:gridColumn  header="统筹类型" dataIndex="eae005" editor="select" edited="false" codeType="eae005" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>
<script>
	Ext.onReady(function(){
	

		document.all.start.value=SysParam.sysdate.format('Y-m'); //默认设置页面


	
	});	
</script>

</odin:base>
</body>
</html>
 <tags:SysCalControl/>

