<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>不予报销备案</title>
<odin:head/>
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="verifyEspecially.js"></script>
<script type="text/javascript" src="getPerCaseChkStub.js"></script>
<script type="text/javascript" src="getInfoStub.js"></script>
<body>
<odin:base>
<br>
<br>
<tags:BasicMedNewInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="新增"  handler="doNew"/>
	<odin:buttonForToolBar  text="保存" handler="doSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<odin:hidden property="akc021" />


<odin:gridSelectColJs name="aka130" codeType="aka130"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz030" codeType="eaz030"></odin:gridSelectColJs>
<odin:grid property="grid1" title="已有审核记录" width="768" height="200" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="eaz031" />
  <odin:gridDataCol name="aka130" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="aaz107" />
  <odin:gridDataCol name="eke009" />
  <odin:gridDataCol name="akc190" />
  <odin:gridDataCol name="aae235" />
  <odin:gridDataCol name="aae236" /> 
  <odin:gridDataCol name="akc264" />   
  <odin:gridDataCol name="eaz030"/>
  <odin:gridDataCol name="aae013" />
  <odin:gridDataCol name="aae011" />
  
  <odin:gridDataCol name="aae036" isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="人员个案稽查ID" hidden="true" dataIndex="eaz031"/>
  <odin:gridColumn  header="报销类型" editor="select" codeType="aka130" edited="false" dataIndex="aka130" width="90"/>
  <odin:gridColumn  header="医疗机构" dataIndex="aae044" width="130"/>
  <odin:gridColumn  header="就诊医院ID" hidden="true" dataIndex="aaz107" />
  <odin:gridColumn  header="发票号" dataIndex="eke009" width="90"/>
  <odin:gridColumn  header="住院号" dataIndex="akc190" width="90"/>
  <odin:gridColumn  header="就诊开始时间" dataIndex="aae235" width="120"/>
  <odin:gridColumn  header="就诊结束时间" dataIndex="aae236" width="120"/>
  <odin:gridColumn  header="总费用" dataIndex="akc264" width="100"/> 
  <odin:gridColumn  header="稽核状态" editor="select" codeType="aka130" edited="false" dataIndex="eaz030" width="80"/>
  <odin:gridColumn  header="原因说明" dataIndex="aae013" width="100"/>
  <odin:gridColumn  header="稽核人"  dataIndex="aae011" width="80"/>
  <odin:gridColumn  header="稽核时间"  dataIndex="aae036" isLast="true" width="100"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	 		{
	        	data:[]
	    	}				
		</odin:gridJsonData>		
</odin:grid>

<table width="98%">
<tr>
<td>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/verifyespecially/SaveAction.do?method=save">
<odin:groupBox title="审核记录明细">
<table border="0" id="tab" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr> 
	   <odin:select property="aka130" label="报销类型" codeType="aka130" size="16" required="true"  filter="aaa102 in('12','13','15','21' ,'23','26','31','32','17','27','28' )"/>
	   <odin:dateEdit property="aae235" label="开始时间" size="16" required="true"  onkeydown="doTab(this)" onblur="doTime(this)"/>
	   <odin:dateEdit property="aae236" label="结束时间" size="16" required="true" onkeydown="doTab(this)" onblur="doAae031(this)"/>  
	   <odin:select property="aae044" required="true" hideTrigger="true" displayField="value" minChars="2" onchange="getAaz107" 
		     	 	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"  tpl="odin.showValueAndFilterCodeFtl" size="16" label="医疗机构">		   
  	   </odin:select>	
	   <odin:textEdit property="akb020" label="<a href=javascript:openQuery();>高级</a>"   width="0" />	
   </tr>
   <tr>  
    <odin:textEdit property="eke009" label="发票号" size="19" required="true"/>
       <odin:textEdit property="akc190" label="住院号" size="19"  required="true" />
   	   <odin:textEdit property="akc264" label="总费用" size="19" required="true"/>
	   <odin:select property="eaz030" label="稽查状态" codeType="eaz030" size="13" required="true" />
       
       <odin:hidden property="aaz107" />
       <odin:hidden property="aac001" />
       <odin:hidden property="aac003" />
       <odin:hidden property="eaz031" />
       <odin:hidden property="aae140" />
       <odin:hidden property="eae020" />
   </tr>
   <odin:textEdit property="aae013" label="原因说明"  colspan="10" size="126"/>
</table>
</odin:groupBox>                      
</odin:form>

<odin:gridSelectColJs name="eke085" codeType="eke085"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz030" codeType="eaz030"></odin:gridSelectColJs>
<odin:grid property="grid2" title="变更信息" width="768" height="200" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="eaz031" />
  <odin:gridDataCol name="eke085" />
  <odin:gridDataCol name="eaz030" />
  <odin:gridDataCol name="aae011" />
  <odin:gridDataCol name="aae036" />
  <odin:gridDataCol name="aae013" isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="人员个案稽查ID" hidden="true" dataIndex="eaz031"/>
  <odin:gridColumn  header="原稽查状态" editor="select" codeType="eke085" edited="false" dataIndex="eke085" width="50"/>
  <odin:gridColumn  header="现稽查状态" editor="select" codeType="eaz030" edited="false" dataIndex="eaz030" width="50"/>
  <odin:gridColumn  header="经办人"  dataIndex="aae011" width="50"/>
  <odin:gridColumn  header="经办时间"  dataIndex="aae036" width="60"/>
  <odin:gridColumn  header="备注"  dataIndex="aae013" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	 		{
	        	data:[]
	    	}				
		</odin:gridJsonData>		
</odin:grid>
</td>
</tr>
</table>
 
</odin:base>
</body>
</html>

