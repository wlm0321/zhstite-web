<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%><html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>特药特检特治登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="EspecialListReg.js"></script>
<script type="text/javascript" src="checkMsgStub.js"></script>
<script>
	function qingKong(){
		odin.reset();
		}
</script>
</head>   
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/especiallistreg/DoSaveAction.do?method=doSave" method="post">
 
 
<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" />
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae140"/>
<odin:hidden property="flag"/>
<odin:hidden property="aka120"/>
<odin:hidden property="aaz267"/>
<odin:hidden property="aaz107"/>
<odin:hidden property="aaz217"/>

<odin:groupBox title="登记信息">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">

<tr>

   	   <odin:textEdit property="akc226" label="申请数量" required="true" size="21" />
   
<odin:select property="aka121" label="就诊疾病" codeType="aka035" required="true" size="17" />
   
      <odin:select property="ake001" codeType="ake001" label="申请目录"  required="true" size="21"  colspan="3"/>

    </tr>  
     <tr>
     <odin:textEdit property="eke066" label="核准数量" required="true"  size="21" />
      <odin:textEdit property="eke072" label="申请医生" size="21" />
    
    <td colspan="3">
     <table>
    <tr>
    <td width="24"></td>
    <odin:select property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo"
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showValueAndFilterCodeFtl" size="21" required="true" label="申请医院">		   
   	  </odin:select>	
   	  <td > <a href=javascript:openQuery();><font size="2">高级</font></a></td>
   	</tr>
   	  </table>
 	 </td>   
     </tr>
    
    <odin:textEdit property="akc030" label="申请原因" required="true" size="120" colspan="7"/>
     

 

    
</table>
</odin:groupBox>

<odin:grid autoFill="false" property="grid1" width="780" height="400" title="登记明细信息" rowDbClick="doDbClick" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="aaz308" />

         <odin:gridDataCol name="eke130" />
	  <odin:gridDataCol name="aae044" />
	  <odin:gridDataCol name="aaz267" />


	  <odin:gridDataCol name="akc030" />
	  <odin:gridDataCol name="eke072" />
	  <odin:gridDataCol name="aka121" />
	  <odin:gridDataCol name="aka120" />
	  <odin:gridDataCol name="ake001" />
	  <odin:gridDataCol name="akc226" />
	  <odin:gridDataCol name="eke066" />	 
	  <odin:gridDataCol name="aae127" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
   <odin:gridColumn  header="" hidden="true" dataIndex="aaz308" width="70"/>
	  <odin:gridColumn  header="入院日期" dataIndex="eke130"  width="70"/>
	 
	  <odin:gridColumn  header="申请医院" dataIndex="aae044" width="100"/>
	  <odin:gridColumn  header="" hidden="true" dataIndex="aaz267" width="100"/>
	  
	
	   <odin:gridColumn  header="申请原因" dataIndex="akc030" width="100"/>
	   <odin:gridColumn  header="主治医生" dataIndex="eke072"  width="100"/>
	   <odin:gridColumn  header="就诊疾病" dataIndex="aka121" width="100"/>
	   <odin:gridColumn  header="疾病编码" dataIndex="aka120" width="100"/>
	   <odin:gridColumn  header="申请目录" dataIndex="ake001" width="100"/>
	   <odin:gridColumn  header="申请数量" dataIndex="akc226" width="70"/>
	   <odin:gridColumn  header="核准数量" dataIndex="eke066"  width="70"/>
	   <odin:gridColumn  header="申请日期" dataIndex="aae127" isLast="true" width="100"/>
	
</odin:gridColumnModel>
	<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
</odin:grid>   

</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
	    document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    var aac001=document.all.aac001.value;
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
</script>
</body>
</html>

