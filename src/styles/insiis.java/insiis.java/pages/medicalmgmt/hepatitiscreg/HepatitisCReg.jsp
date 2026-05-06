<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>规定病登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/egresshospitalize/checklbfStub.js"></script>
<script type="text/javascript" src="checkMsgInfoStub.js"></script>
<script type="text/javascript" src="HepatitisCReg.js"></script>
<script type="text/javascript" src="getAka035KeyAndValueStub.js"></script>
<script type="text/javascript" src="checkAka120Stub.js"></script>

<script type="text/javascript" src="getAae005dyStub.js"></script>
<script type="text/javascript" src="getAae014ybStub.js"></script>
<script type="text/javascript" src="getEac101ybStub.js"></script>
<script type="text/javascript" src="getTelToAcc001Stub.js"></script>

<script>
	function qingKong(){
		odin.reset();
		}
</script>
</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="回执单打印(<U>D</U>)" handler="printInfo" iconCls="iconToolBarBtnPrint"/>
	<odin:separator />
	<odin:buttonForToolBar text="病历打印(<U>P</U>)" handler="printbl" />
	<odin:separator />
	<odin:buttonForToolBar text="新增(<U>S</U>)" handler="doSave" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:buttonForToolBar text="更新(<U>S</U>)" handler="doUpdate" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:buttonForToolBar text="删除(<U>C</U>)" handler="deleteInfo"  iconCls="iconToolBarBtnRemove" />
	<odin:separator />
	<odin:buttonForToolBar text="终止(<U>S</U>)" handler="doEnd" iconCls="iconToolBarBtnSave" />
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
<tags:BasicEmpInfo   onPersonSelected="checkRetrieAdminAudit" />
<odin:form styleId="thisForm" action="/com/insigma/siis/local/module/medicalmgmt/especialdiseasereghos/Save1Action.do?method=save1" method="post">

<odin:hidden property="aae005"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="eka003"/>
<odin:hidden property="aka121"/>
<odin:hidden property="flag"/>
<odin:hidden property="flag1"/>
<odin:hidden property="eka010"/>
<odin:hidden property="aaz267"/>
<odin:hidden property="ekz001"/>
<odin:hidden property="akc021"/>

<odin:groupBox title="登记信息">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
	 <odin:select  property="aka120" codeType="aka035_sp" label="疾病名称" required="true" size="28" editor="false" value="0000025" readonly="true" />
	 <odin:dateEdit property="aae030" label="生效时间" onkeydown="doTab(this)" required="true" onblur="doTime(this)" size="15"/>
     <odin:dateEdit property="aae031" label="失效时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="15"/>	
   </tr>  
   <tr>
     <odin:textEdit colspan="7" property="ake024" label="病情描述" size="121" />
   </tr>  
   <tr>
     <odin:textEdit colspan="7" property="ekc030" label="主要治疗方针" size="121" />
   </tr>
   <tr>
     <odin:textEdit colspan="7" property="aae013" label="备注" size="121" />
   </tr>
   <tr>
	 <odin:numberEdit property="eac101" label="医保联系手机" size="21"/>
     <odin:textEdit property="aae0142" label="医保其他联系电话" size="40"/>	
   </tr>
   <tr>
     <odin:select property="aaz107" label="就诊医院" codeType="AKB020" value="33040032005" readonly="true" size="40" /> 
     <odin:select property="aaz107_2" label="就诊药店" codeType="AKB020" value="33040000100" readonly="true" size="40"/>
   </tr>
</table>
</odin:groupBox> 

<odin:groupBox title="其他部门共享信息">
<table border="0" id="myform2" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
	 <odin:textEdit property="tel" label="绑定手机" size="21" readonly="true"/>
     <odin:textEdit property="aae005dy" label="养老待遇联系电话" size="40" readonly="true"/>	
   </tr>
</table>
</odin:groupBox>

<odin:gridSelectColJs name="eka010" codeType="eka010"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae016" codeType="aae016"></odin:gridSelectColJs>
<odin:grid autoFill="false" property="grid1" width="780" height="200" title="登记明细信息" rowDbClick="doDbClick" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
   <odin:gridDataCol name="aaz267" />
   <odin:gridDataCol name="aae016" />
   <odin:gridDataCol name="eka010" />
   <odin:gridDataCol name="ekz001" /> 
   <odin:gridDataCol name="eka003" /> 
   <odin:gridDataCol name="aae013" /> 
   <odin:gridDataCol name="aae030" />
   <odin:gridDataCol name="aae031" />
   <odin:gridDataCol name="aka121" />
   <odin:gridDataCol name="aka120" />
   <odin:gridDataCol name="aae044" /> 
   <odin:gridDataCol name="aae044_2" /> 
   <odin:gridDataCol name="aaz107"  /> 
   <odin:gridDataCol name="aaz107_2"  /> 
   <odin:gridDataCol name="ekc030" /> 
   <odin:gridDataCol name="ake024"  /> 
   <odin:gridDataCol name="aae011"  /> 
   <odin:gridDataCol name="aae036"  isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
   <odin:gridColumn  header="登记流水号" dataIndex="aaz267" hidden="true" width="100"/> 
   <odin:gridColumn  header="登记类型" dataIndex="eka010" hidden="true"  width="70"  edited="false" codeType="eka010" editor="select"/>
   <odin:gridColumn  header="审核状态" dataIndex="aae016" hidden="true" codeType="aae016" editor="select"  width="60"/>
   <odin:gridColumn  dataIndex="ekz001" hidden="true" width="100"/>
   <odin:gridColumn  dataIndex="eka003" hidden="true" width="100"/>
   <odin:gridColumn  dataIndex="aae013" hidden="true" width="100"/>
   <odin:gridColumn  header="生效时间" dataIndex="aae030" width="100"/>
   <odin:gridColumn  header="失效时间" dataIndex="aae031" width="100"/>
   <odin:gridColumn  header="" dataIndex="aka120" hidden="true" width="100"/>
   <odin:gridColumn  header="就诊医院" dataIndex="aae044" width="250" />
   <odin:gridColumn  header="就诊药店" dataIndex="aae044_2" width="250" />
   <odin:gridColumn  header="疾病名称" dataIndex="aka121" width="100"/>
   <odin:gridColumn  header="主要治疗方针" dataIndex="ekc030" width="120" />
   <odin:gridColumn  header="就诊医院id" dataIndex="aaz107" hidden="true" width="120" />
   <odin:gridColumn  header="就诊药店id" dataIndex="aaz107_2" hidden="true" width="120" />
   <odin:gridColumn  header="病情描述" dataIndex="ake024" width="150" />
   <odin:gridColumn  header="经办人" dataIndex="aae011"  width="100" /> 
   <odin:gridColumn  header="经办时间" dataIndex="aae036" width="100" isLast="true"/> 
 
</odin:gridColumnModel>
	<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
</odin:grid>   


</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>

