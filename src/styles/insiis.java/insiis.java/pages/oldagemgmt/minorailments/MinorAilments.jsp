<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>小病包干</title>
<odin:head/>
<script type="text/javascript" src="MinorAilments.js"></script>
<script type="text/javascript" src="searchPersonInfoStub.js"></script>
<tags:BasicExcelReadAndExp/>

<odin:MDParam></odin:MDParam>
<tags:SysParam/>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/minorailments/SaveAction.do?method=save" method="post">

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<table width="100%" align="center" >
<tr>
	<td>
 <odin:groupBox title="查询条件">
<table width="100%" align="center" >
<odin:tabLayOut/>
<tr>					
	
	<odin:select property="aaa111" label="专管员" codeType="AAA111" filter="aaa102 in ('0','1','2')"/>  
	<odin:select property="aaa036" label="项目代码" data="['101332', '离休医疗费节约奖励'],['101449', '离休预发定额医疗费'],['101346', '企业异地小病包干费'],['101320', '企业异地体检费'],['106002', '军转和政调企医药费救助']"/>
	   	 			

</tr>
<tr>

	<td></td><td></td><td></td>
	<td >
		<odin:button text="查询" handler="doQuery"/>
	</td>
</tr>			
</table>
</odin:groupBox>
</td>	   
</tr>
</table>

	<odin:hidden property="params"/>


<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>


	
	<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs> 
	<odin:gridSelectColJs name="eab009" codeType="eab009" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eae003" codeType="eae003" ></odin:gridSelectColJs>
    <odin:gridSelectColJs name="aae116" codeType="aae116" ></odin:gridSelectColJs> 
	<odin:editgrid property="list" title="新增人员列表" counting="true" grouping="true" groupCol="hz" width="775" height="400" autoFill="false" sm="row">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="hz" /> 
		<odin:gridDataCol name="check" />
		<odin:gridDataCol name="aac001" />
		
		<odin:gridDataCol name="aae116" />
		<odin:gridDataCol name="aaz308" />
		<odin:gridDataCol name="eac001" />	
		<odin:gridDataCol name="aab001" />
		<odin:gridDataCol name="aab004" />		
		<odin:gridDataCol name="aac003" /> 
		<odin:gridDataCol name="aae135" />   
	 	<odin:gridDataCol name="aaa036" /> 
		<odin:gridDataCol name="aaa037" /> 
		<odin:gridDataCol name="eae003" /> 
		<odin:gridDataCol name="eac046" isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn/>
		<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
		<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
		<odin:gridColumn  header="" dataIndex="aac001" hidden="true" width="55"/>
		<odin:gridColumn  header="" dataIndex="aaz308" hidden="true" width="55"/>
		
		<odin:gridColumn  header="社保编码"  dataIndex="eac001"  width="100"/>
		<odin:gridColumn  header="单位编码"  dataIndex="aab001"  width="80"/>
		<odin:gridColumn  header="单位名称"  dataIndex="aab004"  width="100"/>
		
		<odin:gridColumn  header="姓名"  dataIndex="aac003"  width="80"/>
		<odin:gridColumn  header="身份证号"  dataIndex="aae135" width="130"/>
		<odin:gridColumn  header="待遇状态" dataIndex="aae116"  editor="select" edited="false" width="55"/>
  		<odin:gridColumn  header="待遇项目代码"  dataIndex="aaa036" width="50"/>
  		<odin:gridColumn  header="待遇项目名称"  dataIndex="aaa037" width="120"/>
  		<odin:gridColumn  header="险种" width="100" dataIndex="eae003" editor="select" edited="false"/>
  		
		<odin:gridColumn  header="金额" dataIndex="eac046" width="80" isLast="true"  renderer="defaultSumRender" countType="sum" width="100" editor="number"  />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
        	data:[]       
    	}
	</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
<script>
	Ext.onReady(function(){		
		

	});
</script>
</odin:base>
</body>
</html>
 <tags:SysCalControl/>
 <tags:SysParam />

