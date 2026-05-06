<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>筹资清单</title>
<odin:head/>


<script type="text/javascript" src="getFinancingListStub.js"></script>
<script type="text/javascript" src="financing.js"></script>


</head>

<body>
<odin:base>
<tags:BasicExcelReadAndExp/>
<odin:hidden property="aac147" />


<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar text="查询"  handler="queryGrid" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData" isLast="true" ></odin:buttonForToolBar>
</odin:toolBar>


<table><tr><td height="26" >&nbsp;</td></tr></table>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>


<odin:groupBox title="查询信息">
	<table border="0" align="right" width="100%"  cellpadding="0" cellspacing="0" >
	   <tr>
	   	   <odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false" filter="(aaa102 in('330400','330402','330403','330411'))" required="true" onchange="getEab009()" />
		   <odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false"  required="false" onchange="getEab030()"/>
		   <odin:select property="eab030" label="所属社区/村"  codeType="EAB030"  editor="false" required="false" />
	   </tr> 
	   <tr>
	    	<odin:select property="bac150" label="划分类型" codeType="BAC150"  editor="false" required="false" />
	    	<odin:select property="sfcz" label="是否筹资" editor="true"  data="['0','否'],['1','是']" />
	    	<odin:textEdit property="bab107" label="被征地名称"></odin:textEdit>
	   </tr>   
 </table>
</odin:groupBox>



<odin:editgrid  property="grid3"   autoFill="false"  height="500"   >
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="bac150"/>	
	    <odin:gridDataCol name="aac003"/>
	    <odin:gridDataCol name="aac147"/>
	    <odin:gridDataCol name="aac004"/>
	    <odin:gridDataCol name="bac006"/>
	    <odin:gridDataCol name="bac148"/>
	    <odin:gridDataCol name="aab301"/>
	    <odin:gridDataCol name="aaf013"/>
	    <odin:gridDataCol name="aaf030"/>
	    <odin:gridDataCol name="bab107"/>
	  	<odin:gridDataCol name="bab110"/>
	  	<odin:gridDataCol name="sfcz" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="划分类型" dataIndex="bac150" width="60" hidden="false"/>
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="60" hidden="false"/>
		<odin:gridColumn  header="身份证" dataIndex="aac147" width="110" hidden="false"/>
		<odin:gridColumn  header="性别" dataIndex="aac004" width="40" hidden="false"/>
		<odin:gridColumn  header="出生日期" dataIndex="bac006" width="65" hidden="false"/>
		<odin:gridColumn  header="年龄" dataIndex="bac148" width="40" hidden="false"/>
		<odin:gridColumn  header="统筹区" dataIndex="aab301" width="60" hidden="false"/>
		<odin:gridColumn  header="乡镇（街道）" dataIndex="aaf013" width="85" hidden="false"/>
		<odin:gridColumn  header="村（社区）" dataIndex="aaf030" width="85" hidden="false"/>
		<odin:gridColumn  header="项目名称" dataIndex="bab107" width="90" hidden="false"/>
		<odin:gridColumn  header="征地时间" dataIndex="bab110" width="65" hidden="false"  />  
		<odin:gridColumn  header="是否筹资" dataIndex="sfcz" width="60" hidden="false"  isLast="true"/>	
	</odin:gridColumnModel>
	<odin:gridJsonData>{data:[]}</odin:gridJsonData>
</odin:editgrid>


</odin:base>
</body>
</html>

<tags:SysCalControl/>
<tags:SysParam/>

