<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>慢性病药品明细</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="ChronicDiseaseDrugList.js"></script>
<script type="text/javascript" src="getMedicineByIdStub.js"></script>
</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="保存" handler="save"  />
	<odin:separator />
	<odin:buttonForToolBar text="删除" handler="del"  />
	<odin:separator />
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
 
 <odin:form styleId="thisForm"
		action="/com/insigma/siis/local/module/medicalmgmt/chronicdiseaseregsave/SaveAction.do?method=save"
		method="post">
	 	  <odin:hidden property="rowId" value='0'/>
		  <odin:hidden property="aac001" />
		  <odin:hidden property="ake001" />
		  <odin:hidden property="ake002" />
		  
	<odin:groupBox title="登记信息">
		<table border="0" id="myform" align="center" width="98%"
			cellpadding="0" cellspacing="0">
			<tr>
			<odin:textEdit property="aaz267" label="申请单编号" size="20"/>
				<odin:select property="aka121" label="疾病名称" codeType="aka035_ch" onchange="getaka1201"
					 size="20" editor="false" required="true"/>
				<odin:textEdit property="aka120" label="疾病编码" size="20" required="true"/>
				<odin:hidden property="flag"/>
			</tr>
			<tr>
				<odin:dateEdit property="aae030" label="开始时间" format="Ymd" required="true"
					size="20" />
				<odin:dateEdit property="aae031" label="结束时间" format="Ymd" size="20" />
				<odin:textEdit property="aac003s" label="申请医生姓名"  required="true"
					size="20" />
			</tr>
			<tr>
				<odin:select colspan="4" property="aae044" hideTrigger="true" required="true"
					displayField="value" size="70" minChars="2" onchange="getInfo"
					url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
					editor="true" tpl="odin.showValueAndFilterCodeFtl" label="主要就诊医院1">
				</odin:select>
		   		<odin:textEdit property="aaz107" size="20" required="true"></odin:textEdit>
				
			</tr>
			<tr>
				<odin:textEdit colspan="6" property="ake024" label="临床诊断" 
					 size="100" />
			</tr>
			<tr>
				<odin:textEdit colspan="4" property="aae013" label="备注" size="100" />
			</tr>
		</table>
	</odin:groupBox>

	
	<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="doadd" tooltip="增加行数据" isLast="true"></odin:buttonForToolBar>
	
</odin:toolBar>

<odin:gridSelectColJs name="ake002"></odin:gridSelectColJs>
<odin:editgrid property="grid1" autoFill="false"  pageSize="200" forceNoScroll="false"
 beforeedit="getRow" afteredit="queryExpItem1" topBarId="myToolBar"
	 url="/common/pageQueryAction.do?method=query" width="800" height="300" isFirstLoadData="true" >
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		  <odin:gridDataCol name="ekz027" />
		  <odin:gridDataCol name="aac001" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />
		  <odin:gridDataCol name="aka070" />
		  <odin:gridDataCol name="aka061" />
		  <odin:gridDataCol name="aka074" />
		  <odin:gridDataCol name="eke003" />
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aka068" type="float" />
		  <odin:gridDataCol name="aae030" />     
		  <odin:gridDataCol name="aae031" />
		  <odin:gridDataCol name="aae036" />
      	  <odin:gridDataCol name="aae013" />
		  <odin:gridDataCol name="aae100"  isLast="true" /> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  header="ekz027" dataIndex="ekz027" hidden="true"/>
		  <odin:gridColumn  header="aaz267" dataIndex="aaz267" hidden="true"/>
		  <odin:gridColumn  header="aac001" dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="中心编码" dataIndex="ake001" width="120" edited="true" editor="text" />
		  <odin:gridColumn header="项目名称" minChars="2" dataIndex="ake002" hideTrigger="true" 
		  onSelect="getMedicineById1" tpl="medicineSearchCandidateTpl" pageSize="5" store="myDataStore"
		   displayField="ake002" editor="select" edited="true" upperOrLower="1" width="240"/>
	      <odin:gridColumn  header="中心剂型*" dataIndex="aka070" width="60" edited="true" editor="text"/>
          <odin:gridColumn  header="商品名" dataIndex="aka061" width="120" edited="true" editor="text"/>
          <odin:gridColumn  header="规格*" dataIndex="aka074"  width="70" edited="true" editor="text"/>
	      <odin:gridColumn  header="用法用量*" dataIndex="eke003" width="60" edited="true" editor="text"/>
		  <odin:gridColumn  header="数量" dataIndex="akc226" width="40" edited="true" editor="text"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="60" edited="true" editor="text"/>
	      <odin:gridColumn  header="开始时间" dataIndex="aae030" width="80" edited="true" editor="text"/>
		  <odin:gridColumn  header="结束时间" dataIndex="aae031" width="80" edited="true" editor="text"/>
		  <odin:gridColumn  header="经办时间" dataIndex="aae036" width="140"  editor="text" />
		  <odin:gridColumn  header="备注" dataIndex="aae013" width="100" edited="true" editor="text"/>
		  <odin:gridColumn  header="当前有效标志" dataIndex="aae100" hidden="true" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{
	        data:[]
	    }
	    </odin:gridJsonData>
</odin:editgrid>
	</odin:form>
<script>
var obj = window.dialogArguments;
Ext.onReady(function(){
 	doinitwin();
});
	<odin:gridJsonDataModel id="ekz027" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aaz267" />
		<odin:gridDataCol name="aac001"/>
		<odin:gridDataCol name="ake001"/>
		<odin:gridDataCol name="ake002"/>
		<odin:gridDataCol name="aka070"/>
		<odin:gridDataCol name="aka061"/>
		<odin:gridDataCol name="aka074"/>
		<odin:gridDataCol name="eke003"/>
		<odin:gridDataCol name="akc226"/>
		<odin:gridDataCol name="aka068"/>
		<odin:gridDataCol name="aae030"/>
		<odin:gridDataCol name="aae031"/>
		<odin:gridDataCol name="aae036"/>
		<odin:gridDataCol name="aae013"/>
		<odin:gridDataCol name="ekz027"/>
		<odin:gridDataCol name="aae100" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:dataStore name="myDataStore" url="/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/SearchMedicineAction.do?method=searchMedicine" >
	</odin:dataStore>
	<odin:template name="medicineSearchCandidateTpl">
		'<tpl for="."><div class="search-item" style="width=500px">',
		'<p><span class="listname">{ake002}</span>,<span class="listsex">{aka070}</span>',
		'<span class="lista">,{aka065}</span>,<span class="listb">{ake003}</span></p>',
		'</div></tpl>'
	</odin:template> 
	
</script>
</odin:base>
</body>
</html>

