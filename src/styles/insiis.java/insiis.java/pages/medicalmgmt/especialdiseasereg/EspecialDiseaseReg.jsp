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
<script type="text/javascript" src="EspecialDiseaseReg.js"></script>
<script type="text/javascript" src="getAka035KeyAndValueStub.js"></script>
<script type="text/javascript" src="checkAka120Stub.js"></script>

<script type="text/javascript" src="getAae005dyStub.js"></script>
<script type="text/javascript" src="getAae014ybStub.js"></script>
<script type="text/javascript" src="getEac101ybStub.js"></script>
<script type="text/javascript" src="getTelToAcc001Stub.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/task/taskzw20/getprojidStub.js"></script>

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
	<odin:buttonForToolBar text="病历打印(<U>P</U>)" handler="printbl"   />
	<odin:separator />
	<odin:buttonForToolBar text="新增(<U>S</U>)" handler="doSave" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:buttonForToolBar text="更新(<U>S</U>)" handler="doUpdate" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:buttonForToolBar text="删除(<U>C</U>)" handler="deleteInfo"  iconCls="iconToolBarBtnRemove" />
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
<odin:form styleId="thisForm" action="/com/insigma/siis/local/module/medicalmgmt/especialdiseasereg/SaveAction.do?method=save" method="post">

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
<odin:hidden property="projid"/>

<odin:groupBox title="登记信息">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
	 <odin:select  property="aka120" codeType="aka035_sp" label="疾病名称"  required="true"   size="28" editor="false"  onchange="checkAka1201"  />
	 <odin:dateEdit property="aae030" label="生效时间" onkeydown="doTab(this)" required="true" onblur="doTime(this)" size="15"/>
     <odin:dateEdit property="aae031" label="失效时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="15"/>	
   </tr>  
   <tr>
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
   	<table>
   		<tr>
   	
     <odin:select colspan="3" property="aae044" hideTrigger="true" displayField="value" size="45" minChars="2" onchange="getInfo"
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" 
			     	editor="true" tpl="odin.showValueAndFilterCodeFtl" label="确诊医疗机构">		   
   	 </odin:select>	
     <odin:textEdit colspan="1" property="aaz107" size="28" readonly="true" ></odin:textEdit>
   	 <odin:select colspan="1" property="akb022" codeType="akb022"  readonly="true"  size="15" ></odin:select> 
     <td >&nbsp;&nbsp;<a href=javascript:openQuery();><font size="2">高级</font></a>
     	<odin:textEdit property="g" label="&nbsp;&nbsp;<a href=javascript:open4();>清空</a>" width="0" />	
     </td>
   </tr>
   <tr>
     <odin:select colspan="3" property="aae044_2" hideTrigger="true" displayField="value" size="45" minChars="2" onchange="getInfo_2"
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" 
			     	editor="true" tpl="odin.showValueAndFilterCodeFtl" label="药店1">		   
   	 </odin:select>	
     <odin:textEdit colspan="1" property="aaz107_2" size="28" readonly="true" ></odin:textEdit>
   	 <odin:select colspan="1" property="akb022_2" codeType="akb022"  readonly="true"  size="15" ></odin:select> 
     <td >&nbsp;&nbsp;<a href=javascript:openQuery_2();><font size="2">高级</font></a></td>
     <odin:textEdit property="g2" label="&nbsp;&nbsp;<a href=javascript:open2();>清空</a>" width="0" />	
   </tr>
   <tr>
     <odin:select colspan="3" property="aae044_1" hideTrigger="true" displayField="value" size="45" minChars="2" onchange="getInfo_1"
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" 
			     	editor="true" tpl="odin.showValueAndFilterCodeFtl" label="药店2">		   
   	 </odin:select>	
     <odin:textEdit colspan="1" property="aaz107_1" size="28"  readonly="true" readonly="true" ></odin:textEdit>
   	 <odin:select colspan="1" property="akb022_1" codeType="akb022"  readonly="true"  size="15" ></odin:select> 
     <td >&nbsp;&nbsp;<a href=javascript:openQuery_1();><font size="2">高级</font></a></td>
     <odin:textEdit property="g1" label="&nbsp;&nbsp;<a href=javascript:open1();>清空</a>" width="0" />	
   </tr>
   <tr style="display:none">
     <odin:select colspan="3" property="aae044_3" hideTrigger="true" displayField="value" size="45" minChars="2" onchange="getInfo_3"
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" 
			     	editor="true" tpl="odin.showValueAndFilterCodeFtl" label="中草药就诊医院2" >		   
   	 </odin:select>	
     <odin:textEdit colspan="1" property="aaz107_3" size="28"  readonly="true" readonly="true" ></odin:textEdit>
   	 <odin:select colspan="1" property="akb022_3" codeType="akb022"  readonly="true"  size="15" ></odin:select> 
     <td >&nbsp;&nbsp;<a href=javascript:openQuery_3();><font size="2">高级</font></a></td>
     <odin:textEdit property="g3" label="&nbsp;&nbsp;<a href=javascript:open3();>清空</a>" width="0" />	
     </tr>
     </table>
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
<odin:gridSelectColJs name="akb022" codeType="AKB022"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb022_1" codeType="AKB022"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb022_2" codeType="AKB022"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb022_3" codeType="AKB022"></odin:gridSelectColJs>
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
   <odin:gridDataCol name="gah001" />
   <odin:gridDataCol name="aae044" /> 
   <odin:gridDataCol name="aae044_2" /> 
   <odin:gridDataCol name="aaz107"  /> 
   <odin:gridDataCol name="aaz107_2"  /> 
   <odin:gridDataCol name="akb022"  /> 
   <odin:gridDataCol name="akb022_2"  /> 
   <odin:gridDataCol name="aae044_1" /> 
   <odin:gridDataCol name="aaz107_1"  /> 
   <odin:gridDataCol name="akb022_1"  /> 
   <odin:gridDataCol name="aae044_3" /> 
   <odin:gridDataCol name="aaz107_3"  /> 
   <odin:gridDataCol name="akb022_3"  /> 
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
   <odin:gridColumn  header="主要就诊医院1" dataIndex="aae044" width="250" />
   <odin:gridColumn  header="主要就诊医院2" dataIndex="aae044_2" width="250" />
   <odin:gridColumn  header="中草药就诊医院1" dataIndex="aae044_1" width="250" />
   <odin:gridColumn  header="中草药就诊医院2" dataIndex="aae044_3" width="250" />
   <odin:gridColumn  header="疾病名称" dataIndex="aka121" width="100"/>
   <odin:gridColumn  header="疾病国家编码" dataIndex="gah001" width="100"/>
   <odin:gridColumn  header="主要治疗方针" dataIndex="ekc030" width="120" />
   <odin:gridColumn  header="主要就诊医院id1" dataIndex="aaz107" hidden="true" width="120" />
   <odin:gridColumn  header="主要就诊医院id2" dataIndex="aaz107_2" hidden="true" width="120" />
   <odin:gridColumn  header="主要就诊医院等级1" dataIndex="akb022" editor="select" codeType="AKB022" hidden="true" width="120" />
   <odin:gridColumn  header="主要就诊医院等级2" dataIndex="akb022_2" editor="select" codeType="AKB022" hidden="true" width="120" />
   <odin:gridColumn  header="中草药就诊医院id1" dataIndex="aaz107_1" hidden="true" width="120" />
   <odin:gridColumn  header="中草药就诊医院id2" dataIndex="aaz107_3" hidden="true" width="120" />
   <odin:gridColumn  header="中草药就诊医院等级1" dataIndex="akb022_1" editor="select" codeType="AKB022" hidden="true" width="120" />
   <odin:gridColumn  header="中草药就诊医院等级2" dataIndex="akb022_3" editor="select" codeType="AKB022" hidden="true" width="120" />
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
<!--<script>
	Ext.onReady(function(){
		getAka035();
		odin.setSelectValue("eka003","0");
	});
</script>
-->
<script>
	Ext.onReady(function(){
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
</script> </body>
</html>
<tags:SysParam/>

