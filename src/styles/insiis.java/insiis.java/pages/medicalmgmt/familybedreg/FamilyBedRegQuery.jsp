<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>家庭病床登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="FamilyBedRegQuery.js"></script>
<script type="text/javascript" src="checkMsgInfoStub.js"></script>
<script type="text/javascript" src="checkFamBedRelRegStub.js"></script>

</head>
<body>
<odin:base>
 
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:form   action="/com/insigma/siis/local/module/medicalmgmt/familybedreg/SaveAction.do?method=save" method="post">

<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aka121"/> 
<odin:hidden property="flag"/>
<odin:hidden property="flag1"/>
<odin:hidden property="aaz267"/>
<odin:hidden property="aaz308"/>
<odin:hidden property="ekz001"/>
<odin:hidden property="akc021"/>
<odin:groupBox title="家庭病床登记信息">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />

    <tr>
 
      <odin:select colspan="3"   property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo"
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showValueAndFilterCodeFtl" size="45" required="true" label="申请医院">		   
   	 </odin:select>	
   	 <odin:textEdit colspan="1" property="aaz107" size="28"   readonly="true" readonly="true" ></odin:textEdit>
   	 	 	<odin:select colspan="1" property="akb022" codeType="akb022"  readonly="true"  size="20" ></odin:select> 

    <td>  &nbsp;&nbsp; <a href=javascript:openQuery();><font size="2.5">高级</font></a></td>
 
    </tr>
    <tr>

       <odin:dateEdit property="aae030"  required="true" label="建床时间" onkeydown="doTab(this)" required="true"  onblur="doTime(this)" size="17"   />
         <odin:dateEdit property="aae031"  required="true" label="设床时限" onkeydown="doTab(this)"  required="true" onblur="doAae031(this)"  size="17"/>
         <odin:select   property="aka120" codeType="aka035_fm" label="就诊疾病" onchange="getInfo2"  required="true" size="17" colspan="3"  />
  </tr>
      <tr>
 		<odin:textEdit property="ake024" label="病情摘要" colspan="4" required="true" size="70" />
          <odin:textEdit property="eke072" label="主治医生"  size="21" />
    </tr>
  </table>
</odin:groupBox>
</odin:form>
<odin:gridSelectColJs name="aka084" codeType="AKA084"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akf001" codeType="AKF001"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb022" codeType="AKB022"></odin:gridSelectColJs>
<odin:editgrid property="grid1" sm="checkbox" beforeedit="checkItem" autoFill="false" rowDbClick="doDbClick" title="登记明细信息" collapsible="false" width="785" height="200">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aaz308" />
	  <odin:gridDataCol name="aaz267" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />      
	  <odin:gridDataCol name="aae044" />
	  <odin:gridDataCol name="aaz107" />
	  <odin:gridDataCol name="akb022" />
	  <odin:gridDataCol name="aka121" />
	  <odin:gridDataCol name="aka120" />
	  <odin:gridDataCol name="ake024" />
	  <odin:gridDataCol name="mbselect" />
	  <odin:gridDataCol name="aae011" />
	  <odin:gridDataCol name="aae036" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  	<odin:gridColumn  header="" hidden="true" dataIndex="aaz308" width="100"/>
		<odin:gridColumn  header="" hidden="true" dataIndex="aaz267" width="100"/>
	  	<odin:gridColumn  header="建床时间" dataIndex="aae030" width="100"/>
	  	<odin:gridColumn  header="设床时限" dataIndex="aae031" width="100"/>
	  	<odin:gridColumn  header="就诊医院" dataIndex="aae044" width="100"/>
	  	<odin:gridColumn  header="就诊医院" dataIndex="aaz107"  hidden="true" width="100"/>
	   	<odin:gridColumn  header="定点机构类型" dataIndex="akb022" hidden="true" width="100" codeType="akb022" edited="false" editor="select"/> 
	   	<odin:gridColumn  header="主治医生" dataIndex="eke072" width="100"/>	   
	   	<odin:gridColumn  header="疾病名称" dataIndex="aka121" width="100"/>
	   	<odin:gridColumn  header="疾病名称" dataIndex="aka120" hidden="true"  width="100"/>
	  	<odin:gridColumn  header="病情描述" dataIndex="ake024" width="170"/>
	  	<odin:gridColumn  header="" hidden="true" dataIndex="mbselect" />
	  	<odin:gridColumn  header="经办人" dataIndex="aae011" width="100" />
	  	<odin:gridColumn  header="经办时间" dataIndex="aae036" width="120" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
				{   
			        data:[]
			    }
	</odin:gridJsonData>
</odin:editgrid>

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

