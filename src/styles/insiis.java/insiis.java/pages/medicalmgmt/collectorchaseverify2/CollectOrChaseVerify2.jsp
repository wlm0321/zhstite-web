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
<script type="text/javascript" src="CollectOrChaseVerify2.js"></script>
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
    <odin:keyMapItem key="Q" alt="true" fn="query"></odin:keyMapItem>
	<odin:keyMapItem key="N" alt="true" fn="auditpass"></odin:keyMapItem>
	<odin:keyMapItem key="M" alt="true" fn="auditnopass" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="clear"/>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/collectorchaseverify2/AuditAction.do?method=audit" method="post">
<odin:groupBox title="就诊信息">
	<table>
		<tr>
			<td colspan="1">
				<table id="div_table1" style="display:block">			   	 	
				<tr>
				<td width="4"></td>
			<odin:select property="akc265" label="报销类型" codeType="AKA078" filter=" aaa102 in('1','2','3') "
							editor="false" size="12" />
			<odin:select property="akc264" label="险种类型" codeType="AAE140" filter=" aaa102 in('20','25') "
							editor="false" size="12" onchange="getAaa121" />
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
			<odin:select property="eaz002" label="审核状态" codeType="EAZ002" filter="aaa102 in ('0','1','2')" value="0" editor="false" size="12"/>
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

<odin:gridSelectColJs name="akc264" codeType="AAE140"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akc265" codeType="AKA078"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz002" codeType="EAZ002"></odin:gridSelectColJs>
<odin:editgrid property="kc59" autoFill="false" topBarId="myToolBar" width="784" height="280" title="审核信息"
		 pageSize="100" url="/common/pageQueryAction.do?method=query" bbarId="pagetoolbar" >
	<odin:gridJsonDataModel>	
		<odin:gridDataCol name="check"/>	
		<odin:gridDataCol name="eaz002" /> 
		<odin:gridDataCol name="aaz328" /> 
		<odin:gridDataCol name="aaz002" /> 
		<odin:gridDataCol name="aac001" />
		<odin:gridDataCol name="eac001" />
		<odin:gridDataCol name="aac003" />
		<odin:gridDataCol name="ake008" />  
		<odin:gridDataCol name="ake009" />
		<odin:gridDataCol name="ake010" />
		<odin:gridDataCol name="akc264" />
		<odin:gridDataCol name="akc265" />    
		<odin:gridDataCol name="akc266" />
		<odin:gridDataCol name="aae011" />
		<odin:gridDataCol name="aae036" />
		<odin:gridDataCol name="aae013" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn />	
		<odin:gridColumn header="selectall" dataIndex="check" gridName="kc59" width="40" editor="checkbox" edited="true"/>  
		<odin:gridColumn header="审核状态" dataIndex="eaz002" editor="select" edited="false" width="60"/> 
		<odin:gridColumn header="事件ID" dataIndex="aaz328" width="40" hidden="true" /> 
		<odin:gridColumn header="日志ID" dataIndex="aaz002" width="40" hidden="true" /> 
		<odin:gridColumn header="人员ID" dataIndex="aac001" width="40" hidden="true" /> 
		<odin:gridColumn header="社保编码" dataIndex="eac001" width="80" editor="text" edited="true" />
		<odin:gridColumn header="姓名" dataIndex="aac003" width="80" />
		<odin:gridColumn header="统筹金额" dataIndex="ake008" width="80"  />
		<odin:gridColumn header="当年账户金额" dataIndex="ake009" width="80"  />
		<odin:gridColumn header="历年账户金额" dataIndex="ake010" width="80"  />
		<odin:gridColumn header="险种类型" dataIndex="akc264" edited="false" width="60" editor="select" /> 
		<odin:gridColumn header="报销类型" dataIndex="akc265" edited="false" width="60" editor="select" /> 
		<odin:gridColumn header="原因" dataIndex="akc266" edited="false" width="60"/> 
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
		document.getElementById("div_table1").style.display = "";
	}
});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

