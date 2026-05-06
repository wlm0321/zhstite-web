<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<script type="text/javascript" src="PrintpayCertificate.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>打印工资证明</title>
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
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="compute" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true"  text="打印(<U>P</U>)" handler="print" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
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
  <odin:gridColumn  header="项目代码" dataIndex="aaa036" width="80"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="170"/>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="待遇享受开始年月" dataIndex="aae041" width="120"/>
  <odin:gridColumn  header="待遇享受结束年月" dataIndex="aae042" width="120"/>
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender" width="80" />
  <odin:gridColumn  header="统筹类型" dataIndex="eae005" editor="select" edited="false" codeType="eae005" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>















</odin:base>
</body>
</html>
 <tags:SysCalControl/>





