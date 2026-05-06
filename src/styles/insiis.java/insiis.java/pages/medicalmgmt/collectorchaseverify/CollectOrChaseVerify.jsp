<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>收款或付款审核</title>
<style type="text/css">
	    .listname {
		font-family: "黑体", "宋体";
		font-size: 10px;
		font-weight: bold;
	}
	
.upper{
	text-transform: uppercase; 
}
.lower{
	text-transform:lowercase;
}
</style>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="CollectOrChaseVerify.js"></script>
</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:separator />
	<odin:buttonForToolBar text="审核通过(<U>N</U>)" handler="auditpass" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar text="审核不通过(<U>M</U>)" handler="auditnopass" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="N" alt="true" fn="auditpass"></odin:keyMapItem>
	<odin:keyMapItem key="M" alt="true" fn="auditnopass" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="clear"/>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/collectorchaseverify/AuditAction.do?method=audit" method="post">
<odin:groupBox title="就诊信息">
	<table>
		<tr>
			<td colspan="3" >
			<table>
				<odin:hidden property="aae044"/> 
				<odin:hidden property="aaz107"/>
				<odin:select property="sakb020" codeType="akb020"  hideTrigger="true" minChars="2"  
				url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" displayField="value" 
				editor="true" tpl="odin.showValueAndFilterCodeFtl" onchange="getInfo1" size="50" label="医院">		   
				</odin:select>
				<odin:textEdit property="gaoji1" label="&nbsp;<a href=javascript:openHospitalInfoCommonQuery();>高级</a>" width="0" />					     		     		       
			</table>
			</td>
			<td colspan="1">
				<table id="div_table1" style="display:block">			   	 	
				<tr>
				<td width="4"></td>
			<odin:select property="akc265" label="补支对象" codeType="AKC265" onchange="selectakc265s" editor="false" size="12"/>
			    </tr>
			   	</table>
			</td>
			<td colspan="1">
				<table id="div_table2" style="display:none">			   	 	
				<tr>
				<td width="4"></td>
			<odin:select property="akc2651" label="追款对象" codeType="AKC265"  onchange="selectakc265s" editor="false" size="12"/>
			    </tr>
			   	</table>
			</td>
		</tr>
		<tr>
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="aae036bg" label="经办时间段" size="12" onkeydown="doTab(this)" onblur="doChangeDate(this)" onchange="doChangeDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="aae036ed" size="12" onkeydown="doTab(this)" onblur="doChangeDate(this)" onchange="doChangeDate(this)" />
					</tr>		
				</table>
			</td>	   
			<td colspan="2">
				<table>
					<tr>
			<odin:select property="aae016" label="审核状态" codeType="AAE016" value="0" editor="false" size="12"/>
				</tr>		
				</table>
			</td>	 
		</tr>
	</table>
</odin:groupBox>

<odin:hidden property="flag"/> 
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aaa121"/>
<odin:hidden property="audittype"/>

<odin:gridSelectColJs name="akc265" codeType="AKC265"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akc266" codeType="AKC266"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae016" codeType="AAE016"></odin:gridSelectColJs>
<odin:editgrid property="kc50" autoFill="false" topBarId="myToolBar" width="784" height="280" title="审核信息"
		 pageSize="100" url="/common/pageQueryAction.do?method=query" bbarId="pagetoolbar" >
	<odin:gridJsonDataModel>	
		<odin:gridDataCol name="check"/>	
		<odin:gridDataCol name="aae016" /> 
		<odin:gridDataCol name="aaz328" /> 
		<odin:gridDataCol name="aac001" />
		<odin:gridDataCol name="eac001" />
		<odin:gridDataCol name="aac003" />
		<odin:gridDataCol name="aaz107" /> 
		<odin:gridDataCol name="aae044" /> 
		<odin:gridDataCol name="ake008" />  
		<odin:gridDataCol name="akc265" />    
		<odin:gridDataCol name="akc266" />
		<odin:gridDataCol name="aae011" />
		<odin:gridDataCol name="aae036" />
		<odin:gridDataCol name="aae013" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn />	
		<odin:gridColumn header="selectall" dataIndex="check" gridName="kc50" width="40" editor="checkbox" edited="true"/>  
		<odin:gridColumn header="审核状态" dataIndex="aae016" editor="select" edited="false" width="60"/> 
		<odin:gridColumn header="事件ID" dataIndex="aaz328" width="40" hidden="true" /> 
		<odin:gridColumn header="人员ID" dataIndex="aac001" width="40" hidden="true" /> 
		<odin:gridColumn header="社保编码" dataIndex="eac001" width="80" editor="text" edited="true" />
		<odin:gridColumn header="姓名" dataIndex="aac003" width="80" />
		<odin:gridColumn header="定点机构编码" dataIndex="aaz107" width="40" hidden="true" />
		<odin:gridColumn header="定点机构名称" dataIndex="aae044" width="150"  />
		<odin:gridColumn header="金额" dataIndex="ake008" width="80"  />
		<odin:gridColumn header="性质" dataIndex="akc265" editor="select" edited="false" width="60"/> 
		<odin:gridColumn header="原因" dataIndex="akc266" editor="select" edited="false" width="60"/> 
		<odin:gridColumn header="经办人" dataIndex="aae011" edited="false" width="80"/> 
		<odin:gridColumn header="经办时间" dataIndex="aae036" edited="false" width="130" />
		<odin:gridColumn header="审核人" dataIndex="aae014" edited="false" width="80"/> 
		<odin:gridColumn header="审核时间" dataIndex="aae015" edited="false" width="130" />
		<odin:gridColumn header="备注" dataIndex="aae013" edited="false" width="120" isLast="true"/> 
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
	reset();
	document.all.aaa121.value=MDParam.param1;
	if(MDParam.param1=='K10070'){//追款
		document.getElementById("div_table1").style.display = "none";
		document.getElementById("div_table2").style.display = "block";
	}
});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

