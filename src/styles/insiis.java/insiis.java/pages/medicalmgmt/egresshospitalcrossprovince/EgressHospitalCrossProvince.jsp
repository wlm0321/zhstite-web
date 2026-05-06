<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>跨省转院就医登记</title>
<odin:head />
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="EgressHospitalCrossProvince.js"></script>
 
<script type="text/javascript" src="checkPatRelRegStub.js"></script>
<script type="text/javascript" src="getHisPatientInfoStub.js"></script>
<script type="text/javascript" src="getKc42Stub.js"></script>
<script type="text/javascript" src="getAae005dyStub.js"></script>
<script type="text/javascript" src="getAae014ybStub.js"></script>
<script type="text/javascript" src="getEac101ybStub.js"></script>
<script type="text/javascript" src="getTelToAcc001Stub.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/task/taskzw20/getprojidStub.js"></script>
<body>
<odin:base>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="doSave"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true" fn="deleteInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="回执单打印（新）(<U>D</U>)" handler="printInfoNew" iconCls="iconToolBarBtnPrint"/>
	<odin:separator />
	<odin:buttonForToolBar text="回执单打印(<U>D</U>)" handler="printInfo1" iconCls="iconToolBarBtnPrint"/>
	<odin:separator />
	<odin:buttonForToolBar text="打印(<U>D</U>)" handler="printInfo" iconCls="iconToolBarBtnPrint"/>
	<odin:separator />
	<odin:buttonForToolBar  text="新增(<U>S</U>)" handler="doSave" iconCls="iconToolBarBtnSave"/>	
	<odin:separator />
	<odin:buttonForToolBar  text="修改(<U>S</U>)" handler="doSave1" iconCls="iconToolBarBtnSave"/>	
	<odin:separator />
	<odin:buttonForToolBar  text="删除(<U>D</U>)"  handler="deleteInfo" iconCls="iconToolBarBtnRemove"/>
	
		<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>

<odin:form styleId="thisForm" action="/com/insigma/siis/local/module/medicalmgmt/egresshospitalcrossprovince/DoSaveAction.do?method=doSave" method="post">
<odin:groupBox title="转院信息">
<table border="0" id="mytab1" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
  <tr>  
	 <odin:dateEdit property="aae030"  label="开始时间" onkeydown="doTab(this)" onblur="doTime(this)" required="true" size="21" />
	 <odin:dateEdit property="aae031"  label="结束时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="21"/>
	 <odin:textEdit property="aae007"   label="邮政编码" maxlength="6" size="21"></odin:textEdit>
	<odin:hidden property="aae140"></odin:hidden>

   </tr>
 <tr>
 	  <odin:select property="eae055" codeType="EAE055" label="省"   required="true"  size="21" onchange="eae055Change"/>
     <odin:select property="aaa170" codeType="EAE056" label="市" required="true" size="21"/>  
 </tr>
     <tr>
    <odin:textEdit colspan="7" property="aae013" label="备注"  size="76" />
   </tr>
   <tr>
     <odin:textEdit property="aae044"  label="转出医院"  readonly="true" size="67" colspan="4"/>  
        <td>
	 <table>
      <odin:textEdit property="gaoji2" label="&nbsp;&nbsp;&nbsp;<a href=javascript:openOutMedOrgMgmtQuery2();>高级</a>" width="0" />	
	 
	       <odin:textEdit property="g2" label="&nbsp;&nbsp;<a href=javascript:open2();>清空</a>" width="0" />				     		     		     
 	 
			</table>
	</td>		   	 
	 <odin:hidden property="aaz286"/>
	 <td></td><td></td><td></td><td></td>
   </tr>
     <odin:hidden property="aka083"/>
 	 <odin:hidden property="aaz308"/>
   	 <odin:hidden property="aaz071"/>
	 <odin:hidden property="aac001"/>
	 <odin:hidden property="eac001"/>
	 <odin:hidden property="aae135"/>
	 <odin:hidden property="aac003"/>
	 <odin:hidden property="aaz267"/>
	  <odin:hidden property="eae020"/>
	  
	 <odin:hidden property="flag"/>
	 <odin:hidden property="projid"/>
</table>
</odin:groupBox> 
<odin:groupBox title="登记信息">
<table border="0" id="myform3" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
	<odin:numberEdit property="eac101" label="医保联系手机" size="30" />
     <odin:textEdit property="aae0142" label="医保其他联系电话" size="40" />
   </tr>  
</table>
</odin:groupBox>  
<odin:groupBox title="其他部门共享信息">
<table border="0" id="myform2" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
	 <odin:textEdit property="tel" label="绑定手机" size="30" readonly="true"/>
     <odin:textEdit property="aae005dy" label="养老待遇联系电话" size="40" readonly="true"/>	
   </tr>  
</table>
</odin:groupBox>
</odin:form>
<odin:gridSelectColJs name="aae016" codeType="aae016"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa170" codeType="EAE056"></odin:gridSelectColJs>
<odin:grid autoFill="false" property="grid1" width="780" height="200" title="历史登记信息" rowDbClick="doDbClick" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="aaz267" />
  <odin:gridDataCol name="aaz308" />  
  <odin:gridDataCol name="aae016" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aae007" />
  <odin:gridDataCol name="aaa170" />
  <odin:gridDataCol name="aae013" />
  <odin:gridDataCol name="aae004" /> 
  <odin:gridDataCol name="aae005"  isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="" dataIndex="aaz267" hidden="true"  width="100"/>
  <odin:gridColumn  header="" dataIndex="aaz308" hidden="true"  width="100"/>
  <odin:gridColumn  header="审核状态" dataIndex="aae016"  hidden="true" codeType="aae016" editor="select"  width="60"/>
  <odin:gridColumn  header="开始日期" dataIndex="aae030"    width="100"/>
  <odin:gridColumn  header="失效日期" dataIndex="aae031"  width="100"/>
  <odin:gridColumn  header="邮政编码" dataIndex="aae007"   width="100"/>
  <odin:gridColumn  header="行政区代码" dataIndex="aaa170" codeType="EAE056" editor="select"  width="120"/>
  <odin:gridColumn  header="备注" dataIndex="aae013"   width="100"/>
  <odin:gridColumn  header="家属姓名" dataIndex="aae004"  hidden="true"  width="100"/>
  <odin:gridColumn  header="家属联系电话" dataIndex="aae005"  hidden="true"   width="100" isLast="true"/> 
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
		var nowDate=new Date();
		var abc=nowDate.format("Y-m-d");
		document.all.aae030.value=abc;
		var fDate=new Date(nowDate.valueOf());
		fDate.setMonth(nowDate.getMonth()+24);
		document.all.aae031.value=fDate.format("Y-m-d");
	    document.all.aac001.value='<%=request.getParameter("aac001")%>'; 
	    document.all.projid.value='<%=request.getParameter("projid")%>'; 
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

