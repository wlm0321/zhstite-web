<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>补充特殊病申请登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="checkMsgInfoStub.js"></script>
<script type="text/javascript" src="AllowanceDiseaseReg.js"></script>
<script type="text/javascript" src="getAka035KeyAndValueStub.js"></script>
</head>
<body>
<odin:base>
<script>
	function qingKong(){
		odin.reset();
		}
</script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar text="删除(<U>C</U>)" handler="deleteInfo" iconCls="iconToolBarBtnRemove"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true" fn="deleteInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/allowancediseasereg/SaveAction.do?method=save" method="post">
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aka120"/>
<odin:hidden property="flag"/>
<odin:hidden property="flag1"/>
<odin:hidden property="aaz267"/>
<odin:hidden property="ekz001"/>
<odin:hidden property="akc021"/>
<odin:groupBox title="登记信息">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr> 
	 <odin:textEdit property="eka002" label="证书号" required="true" size="27"/>
	 <odin:select property="eka003" label="并发症标志" codeType="EKA003" required="true" size="24"/>
	 <odin:select property="aka121" label="特殊病种" required="true" onchange="getInfo()" size="24"/>
   </tr>
   <tr>
     <odin:dateEdit property="aae030" label="开始时间" onkeydown="doTab(this)" required="true" onblur="doTime(this)" />
     <odin:dateEdit property="aae031" label="结束时间" onkeydown="doTab(this)" onblur="doAae031(this)"/>
	 <odin:textEdit property="aae005" label="联系电话" size="27"/>
   </tr>
   <tr>
     <odin:textEdit property="aae013" label="备注" size="27"/>
   </tr>
</table>
</odin:groupBox> 
<odin:gridSelectColJs name="eka003" codeType="EKA003"></odin:gridSelectColJs>
<odin:grid autoFill="false" property="grid1" width="775" height="250" title="特殊病种列表" rowDbClick="doDbClick" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="aaz267" />
  <odin:gridDataCol name="ekz001" />
  <odin:gridDataCol name="eka002" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aka121" />
  <odin:gridDataCol name="aka120" />
  <odin:gridDataCol name="aka1201" />
  <odin:gridDataCol name="eka003" /> 
  <odin:gridDataCol name="aae011" /> 
  <odin:gridDataCol name="aae036" /> 
  <odin:gridDataCol name="aae013"  isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="申请单号" dataIndex="aaz267" width="80"/>
  <odin:gridColumn  header="" dataIndex="ekz001" hidden="true" width="80"/>
  <odin:gridColumn  header="证书号" dataIndex="eka002" width="100"/>
  <odin:gridColumn  header="开始日期" dataIndex="aae030" width="100"/>
  <odin:gridColumn  header="终止日期" dataIndex="aae031" width="100"/>
  <odin:gridColumn  header="疾病名称" dataIndex="aka121" width="150"/>
  <odin:gridColumn  header="" dataIndex="aka120" hidden="true" width="100"/>
  <odin:gridColumn  header="" dataIndex="aka1201" hidden="true" width="100"/>
  <odin:gridColumn  header="并发症标志" dataIndex="eka003" codeType="EKA003" editor="select" edited="false" width="100" />
  <odin:gridColumn  header="联系电话" dataIndex="aae005" width="100"/>
  <odin:gridColumn  header="经办人" dataIndex="aae011" width="100"/>
  <odin:gridColumn  header="经办时间" dataIndex="aae036" width="100"/>
  <odin:gridColumn  header="备注" isLast="true" dataIndex="aae013" width="100" />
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
		getAka035();
		odin.setSelectValue("eka003","0");
	});
</script>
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

