<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>体检申请名单</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<script type="text/javascript" src="phyexamapply.js"></script>
<script type="text/javascript" src="queryTjListStub.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/phyexamapply/SaveListAction.do?method=saveList" method="post">
<table width="98%" align="center">
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>   
			 <odin:textEdit property="aae135" label="身份证"   size="23"/>	
			 <odin:textEdit property="aae001" label="医保年度"  value='2009' size="23"/>
			 <odin:textEdit property="aic162" label="退休时间(<=)"   size="23"/>		 
		   </tr>      
		   <tr>   
			 <odin:select property="aab019" label="单位性质" size="20" data="['10','企业'],['40','社会团体'],['60','城镇个体工商户'],['90','*自谋职业'],['91','*灵活就业'],['94','被征地3万'],['95','被征地5万']" />	
			 <odin:select property="akc021" label="人员性质" size="20" data="['20','退休普通人员'],['21','退休公务员'],['22','退休城镇职工']"/>
			 <odin:select property="aac008" label="参保状态" size="20" value='1' codeType="aac008"/>	 
			 <td align="left"><odin:button text="查询" handler ="onQuery" /></td>
		   </tr>   				 
		</table>
	</odin:groupBox>  
   </td>
</tr>	
</table>
<odin:hidden property="grid1Data" />	
<odin:gridSelectColJs name="aac004" codeType="aac004" />
<odin:gridSelectColJs name="akc021" codeType="akc021" />
<odin:gridSelectColJs name="aab019" codeType="aab019" />
<odin:gridSelectColJs name="aac008" codeType="aae116" />
<odin:gridWithPagingTool property="grid1" autoFill="false" title="结算信息" url="/common/pageQueryAction.do?method=query" width="780" height="350">
<odin:gridJsonDataModel root="data" totalProperty="totalCount">
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="aae001" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="aac004" />
  <odin:gridDataCol name="akc021" />
  <odin:gridDataCol name="aac008" />
  <odin:gridDataCol name="aab019" />
  <odin:gridDataCol name="aic162" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="医保年度" dataIndex="aae001" width="60"/>
  <odin:gridColumn  header="人员ID"  dataIndex="aac001" hidden="true" />
  <odin:gridColumn  header="社保编码" dataIndex="eac001" width="80"/>
  <odin:gridColumn  header="姓名"    dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="身份证"   dataIndex="aae135" width="120"/>
  <odin:gridColumn  header="性别" dataIndex="aac004" codeType="aac004" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="人员性质" dataIndex="akc021" codeType="akc021" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="参保状态" dataIndex="aac008" codeType="aac008" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="单位性质" dataIndex="aab019" codeType="aab019" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="退休时间" dataIndex="aic162" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>

<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <odin:select property="akb020" codeType="AKB020" label="医疗机构" />
    <td width="40"></td><odin:textEdit property="ekz044" label="体检定额" required="true" value="150" size="23"/>	<td width="40"></td>
    <td width="40"><odin:button property="btn" text="申请通过" handler ="save" /></td>   
   </tr>
</table> 
</odin:form>
</odin:base>
</body>
</html>

