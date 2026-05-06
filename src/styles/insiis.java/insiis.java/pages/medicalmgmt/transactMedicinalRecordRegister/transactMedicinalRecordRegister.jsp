<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>谈判药品备案登记</title>

<odin:head/>
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="transactMedicinalRecordRegister.js"></script>
<script type="text/javascript" src="getKc56Stub.js"></script>
<script type="text/javascript" src="getTMRRInfoStub.js"></script>
<body>
<odin:base>
<br>
<br>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="回执单打印(<U>D</U>)" handler="printInfo" iconCls="iconToolBarBtnPrint"/>
	<odin:separator />
	<odin:buttonForToolBar text="新增(<U>N</U>)" handler="save" iconCls="iconToolBarBtnAdd"/>
	<odin:buttonForToolBar text="更新(<U>S</U>)" handler="update" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar text="删除(<U>C</U>)" handler="deleteInfo" iconCls="iconToolBarBtnRemove"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form  action="/com/insigma/siis/local/module/medicalmgmt/transactMedicinalRecordRegister/SaveAction.do?method=Save" method="post">
<odin:groupBox title="谈判药品备案登记信息">
<table border="0" id="mytab1" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
		<tr>
		   	<odin:dateEdit property="aae030"  label="开始时间" onkeydown="doTab(this)" onblur="doTime(this)" required="true" size="15" />
	        <odin:dateEdit property="aae031"  label="结束时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="15"/>
		</tr>
     <odin:hidden property="aaz027"/>
     <odin:hidden property="aaz002"/>
     <odin:hidden property="aaz308"/>
     <odin:hidden property="aka083"/>
   	 <odin:hidden property="aaz071"/>
	 <odin:hidden property="aac001"/>
	 <odin:hidden property="eac001"/>
	 <odin:hidden property="aac003"/>
	 <odin:hidden property="aaz267"/>
	 <odin:hidden property="eae020"/>
	 <odin:hidden property="flaglbf"/>
	 <odin:hidden property="flag"/>
</table>
</odin:groupBox> 
<odin:groupBox title="药品登记明细信息">
<table border="0" id="mytab2" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
    <tr>
     <odin:select property="ake001a"  label="药品选择1" required="true" codeType="AAZ233"  size="40"/>
     <odin:select property="saka120a" displayField="value" hideTrigger="true" minChars="2" onchange="getInfo" 
				url="/com/insigma/siis/local/module/common/search/SearchDiseaseAction.do?method=searchDisease" editor="true" tpl="odin.showValueAndFilterCodeFtl" required="true" size="40"  label="疾病名称" >
			</odin:select>  
      
   </tr>
   <tr>
   	<odin:dateEdit property="aae030a"  label="开始时间" onkeydown="doTab(this)" onblur="doTime(this)"  required="true" size="20" />
	 	<odin:dateEdit property="aae031a"  label="结束时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="20"/>
	 	<odin:textEdit property="aka074a"  label="规格"     size="15"/>	  
   </tr>
   <tr>
     <odin:select property="ake001b"  label="药品选择2"   codeType="AAZ233"  size="40" />  
     <odin:select property="saka120b" displayField="value" hideTrigger="true" minChars="2" onchange="getInfo" 
				url="/com/insigma/siis/local/module/common/search/SearchDiseaseAction.do?method=searchDisease" editor="true" tpl="odin.showValueAndFilterCodeFtl"  size="40" label="疾病名称" >
			</odin:select>
    		   	 
   </tr>
   <tr>
   	 <odin:dateEdit property="aae030b"  label="开始时间" onkeydown="doTab(this)" onblur="doTime(this)"  size="20" />
	 	<odin:dateEdit property="aae031b"  label="结束时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="20"/>
	 	<odin:textEdit property="aka074b"  label="规格"     size="15"/>	  
   </tr>
  <tr>
     <odin:select property="ake001c"  label="药品选择3"   codeType="AAZ233"  size="40" />  
     <odin:select property="saka120c" displayField="value" hideTrigger="true" minChars="2" onchange="getInfo" 
				url="/com/insigma/siis/local/module/common/search/SearchDiseaseAction.do?method=searchDisease" editor="true" tpl="odin.showValueAndFilterCodeFtl"  size="40"  label="疾病名称" >
			</odin:select>
     	   	 
   </tr>
   <tr>
   	<odin:dateEdit property="aae030c"  label="开始时间" onkeydown="doTab(this)" onblur="doTime(this)"  size="20" />
	 	<odin:dateEdit property="aae031c"  label="结束时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="20"/>
	 	<odin:textEdit property="aka074c"  label="规格"     size="15"/>	  	
   </tr>
   <tr>
     <odin:select property="ake001d"  label="药品选择4"   codeType="AAZ233"  size="40"/>   
     <odin:select property="saka120d" displayField="value" hideTrigger="true" minChars="2" onchange="getInfo" 
				url="/com/insigma/siis/local/module/common/search/SearchDiseaseAction.do?method=searchDisease" editor="true" tpl="odin.showValueAndFilterCodeFtl"  size="40"  label="疾病名称" >
			</odin:select>
     
  
	</tr>
	<tr>
		<odin:dateEdit property="aae030d"  label="开始时间" onkeydown="doTab(this)" onblur="doTime(this)"  size="20" />
	 	<odin:dateEdit property="aae031d"  label="结束时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="20"/>
	 	<odin:textEdit property="aka074d"  label="规格"     size="15"/>	  
	</tr>
   <tr>
		<odin:textarea property="aae013" label="备注" colspan="10" rows="6" />  
   </tr>
     <tr>
		<odin:textarea property="aae189" label="审批意见" colspan="10" rows="6" />  
   </tr>
</table>
</odin:groupBox> 
</odin:form>
<odin:gridSelectColJs name="aae016" codeType="aae016"></odin:gridSelectColJs>
<odin:grid autoFill="false" property="grid1" width="780" height="200" title="谈判药品备案登记信息" rowDbClick="doDbClick" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="aaz267" />
  <odin:gridDataCol name="aaz308" />
  <odin:gridDataCol name="aae016" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aae013" />
  <odin:gridDataCol name="aae011" /> 
  <odin:gridDataCol name="aae036"  isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="" dataIndex="aaz267" hidden="true"  width="100"/>
  <odin:gridColumn  header="" dataIndex="aaz308" hidden="true"  width="100"/>
  <odin:gridColumn  header="审核状态" dataIndex="aae016"  hidden="true" codeType="aae016" editor="select"  width="60"/>
  <odin:gridColumn  header="开始日期" dataIndex="aae030"    width="100"/>
  <odin:gridColumn  header="失效日期" dataIndex="aae031"  width="100"/>
  <odin:gridColumn  header="备注" dataIndex="aae013"   width="100"/>
  <odin:gridColumn  header="经办人" dataIndex="aae011"  width="100" /> 
  <odin:gridColumn  header="经办时间" dataIndex="aae036" editor="date" width="100" isLast="true"/> 
</odin:gridColumnModel>
	<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
</odin:grid>   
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

