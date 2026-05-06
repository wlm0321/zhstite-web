<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>家庭病床登记审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/egresshospitalize/checklbfStub.js"></script>
<script type="text/javascript" src="FamilyBedReg.js"></script>
<script type="text/javascript" src="checkMsgInfoStub.js"></script>
<script type="text/javascript" src="checkFamBedRelRegStub.js"></script>
<script type="text/javascript" src="getFamilyBedRegInfoStub.js"></script>

</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="病历打印(<U>P</U>)" handler="printbl"   />
	<odin:separator />
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery" />
	<odin:separator />
	<odin:buttonForToolBar text="审核通过(<U>S</U>)" handler="nuclear" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:buttonForToolBar text="审核不通过(<U>S</U>)" handler="nonuclear" iconCls="iconToolBarBtnSave" />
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
<tags:BasicEmpInfo  onPersonSelected="query" />
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/familybedreg/AuditAction.do?method=audit" method="post">

<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aka121"/> 
<odin:hidden property="flag"/>
<odin:hidden property="flag1"/>
<odin:hidden property="aaz267"/>
<odin:hidden property="aaz308"/>
<odin:hidden property="ekz001"/>
<odin:hidden property="eka010"/>
<odin:hidden property="akc021"/>
<odin:hidden property="total"/>
<odin:groupBox title="家庭病床登记审核">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />

    <tr>
      	<odin:select colspan="3" property="aae044" hideTrigger="true" displayField="value" size="45" minChars="2" onchange="getInfo"
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showValueAndFilterCodeFtl"   label="就诊医院">		   
   	 	</odin:select>	
    	<odin:textEdit colspan="1" property="aaz107" size="28"   readonly="true" ></odin:textEdit>
   		<odin:select colspan="1" property="akb022" codeType="akb022"  readonly="true"  size="15" ></odin:select> 
    	<td >&nbsp;&nbsp;<a href=javascript:openQuery();><font size="2">高级</font></a></td>
    </tr>
    <tr>
       <odin:dateEdit property="aae030"   label="生效时间" onkeydown="doTab(this)"  onblur="doTime(this)"   />
         <odin:dateEdit property="aae031"   label="失效时间" onkeydown="doTab(this)"  onblur="doAae031(this)"  />
         <odin:select property="aka120" codeType="aka035_fm" label="就诊疾病" onchange="getInfo2" />
    </tr>
      <tr>
 		<odin:textEdit property="ake024" label="病情摘要" colspan="4"  size="75" />
        <odin:textEdit property="eke072" label="主治医生"  size="21" />
      </tr>
        <tr>
    <odin:textEdit colspan="7" property="aae013" label="备注"  size="75" />
   </tr>
  </table>
</odin:groupBox>

<odin:gridSelectColJs name="aka084" codeType="AKA084"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akf001" codeType="AKF001"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eka010" codeType="eka010"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb022" codeType="AKB022"></odin:gridSelectColJs>
<odin:editgrid property="grid1" sm="checkbox" beforeedit="checkItem" autoFill="false" rowDbClick="doDbClick" title="登记明细信息" collapsible="false" width="785" height="200">
<odin:gridJsonDataModel>
		<odin:gridDataCol name="check" />
		<odin:gridDataCol name="eka010" />
		<odin:gridDataCol name="aac003" />
		<odin:gridDataCol name="aae135" />
		<odin:gridDataCol name="ywlx" />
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
 	  	<odin:gridDataCol name="eke072" />
	  	<odin:gridDataCol name="mbselect" />
	  	<odin:gridDataCol name="aae011" />
	  	<odin:gridDataCol name="aae016" />
	  	<odin:gridDataCol name="aae036" isLast="true"/>
	</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridColumn  header="" hidden="true" dataIndex="aaz308" width="100"/>
  		<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox" edited="true" />
		
		<odin:gridColumn  header="申请类型" dataIndex="eka010"  width="70" codeType="eka010"  edited="false" editor="select"/>
		<odin:gridColumn  header="" hidden="true" dataIndex="aaz267" width="100"/>
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="100"/>
		<odin:gridColumn  header="身份证" dataIndex="aae135" width="100"/>
		<odin:gridColumn  header="业务类型" dataIndex="ywlx" width="100"/>
		<odin:gridColumn  header="生效时间" dataIndex="aae030" width="100"/>
		<odin:gridColumn  header="失效时间" dataIndex="aae031" width="100"/>
		<odin:gridColumn  header="就诊医院" dataIndex="aae044" width="160"/>
		<odin:gridColumn  header="就诊医院" dataIndex="aaz107"  hidden="true" width="100"/>
		<odin:gridColumn  header="定点机构类型" dataIndex="akb022" hidden="true" width="100" codeType="akb022" edited="false" editor="select"/> 
		<odin:gridColumn  header="疾病名称" dataIndex="aka121" width="100"/>
		<odin:gridColumn  header="疾病名称" dataIndex="aka120" hidden="true"  width="100"/>
		<odin:gridColumn  header="病情描述" dataIndex="ake024" width="170"/>
		<odin:gridColumn  header="主治医生" dataIndex="eke072" width="100"/>
		<odin:gridColumn  header="" hidden="true" dataIndex="mbselect" />
		<odin:gridColumn  header="经办人" dataIndex="aae011" width="100" />
		<odin:gridColumn  header="业务类型隐藏" dataIndex="aae016" width="100" hidden="true"/>
		<odin:gridColumn  header="经办时间" dataIndex="aae036" width="120" isLast="true" />
		
	</odin:gridColumnModel>
	<odin:gridJsonData>
				{   
			        data:[]
			    }
	</odin:gridJsonData>
</odin:editgrid>
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){	
		document.all.aka083.value=MDParam.param1;
	});
</script>
</body>

