<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>


<html>
<head>
<title>财务凭证制作</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="financecertificate.js"></script>
<script type="text/javascript" src="getAd13Stub.js"></script>
<script type="text/javascript" src="BrowseFinanceCertificateStub.js"></script>
</head>
<body>
<%
com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
String date = com.insigma.siis.local.util.DateUtil.dateToCompactString(s.getSysdate());

%>
<odin:base>
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏" handler="clear" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询" handler="getQuery" />
	<odin:buttonForToolBar  text="制作" handler="save"  />
	<odin:buttonForToolBar isLast="true" text="关闭"  />
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/financecertificate/CreateFinanceCertificateAction.do?method=CreateFinanceCertificate" method="post">
<div id="test1">
  <table>
  	<tr>
  		<odin:select property="ead005" editor="false"  label="账套名称" codeType="EAD005"  required="true" invalidText="账套名称不能为空" />
  		<odin:select property="ead040" editor="false"  label="收支方式" codeType="EAD040"  required="true"/>
  		<odin:select property="ead130" editor="false"  label="收支类型" codeType="EAD130" />
  	</tr>
  	<tr>
  		<odin:textIconEdit property="dis_aaa121" iconClick="open" size="80"  readonly="false" label="业务类型" required="false"  colspan="4" />
  		<odin:hidden property="aaa121"  />
  		<odin:textEdit property="ead041s" label="支付金额"></odin:textEdit>
  	</tr>
  	<tr>
  		<odin:dateEdit property="begin_time" label="收支开始时间" value="<%=date%>" format="Ymd" colspan="2" required="true" />
  		<odin:dateEdit property="end_time" label="收支结束时间"  value="<%=date%>" format="Ymd" colspan="2" required="true" />
  	    <odin:textEdit property="eac001" label="手册号"></odin:textEdit>
  	</tr>
  </table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>
<div id="test2">
  <table>
  	<tr>
  		<odin:numberEdit property="ead154" colspan="2" label="附单张数" invalidText="附单张数不能空" maxlength="3" required="true" value="1"></odin:numberEdit>
  		<odin:dateEdit property="ead153" colspan="2" value="<%=date%>" format="Ymd" invalidText="制单日期不能为空" label="制单日期" required="true"></odin:dateEdit>
  	</tr>
  </table>
</div>
<odin:groupBoxNew contentEl="test2" property="mygroupBox2" collapsible="true" title="财务凭证制作" ></odin:groupBoxNew>
 <div id="div_grid1"></div>
 <odin:toolBar property="myToolBar1">
  <odin:separator />
  <odin:buttonForToolBar text="全选" iconCls="add"    cls="x-btn-text-icon" isLast="true"  tooltip="全部添加" handler="doAddAll"></odin:buttonForToolBar>
</odin:toolBar>  
 		<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead040" codeType="EAD040"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead014" codeType="EAD014"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead130" codeType="EAD130"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="ad13list"  title="财务实收实付数据" width="784"
			height="180" applyTo="div_grid1"  topBarId="myToolBar1"  rowDbClick="doRowClick" >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead028" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="ead041" type="float" />
				<odin:gridDataCol name="ead040"  />
				<odin:gridDataCol name="ead014"/>
				<odin:gridDataCol name="ead131" type="date"/>
				<odin:gridDataCol name="aae008" />
				<odin:gridDataCol name="aae013" />
				<odin:gridDataCol name="aae010" />
				<odin:gridDataCol name="aae009" />
				<odin:gridDataCol name="ead130"/>
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="aae036" type="date" isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="yes" header="财务实收实付ID" align="center"
					width="30" dataIndex="ead028" hidden="true" />
				<odin:gridColumn header="业务类型" editor="select" edited="false"
					codeType="AAA121" width="60" dataIndex="aaa121"  />
				<odin:gridColumn header="记账金额" width="40" align="center"
					dataIndex="ead041" />
				<odin:gridColumn header="收支方式" width="45" required="true" dataIndex="ead040" editor="select" edited="false" codeType="EAD040"/>
				<odin:gridColumn header="社保帐户" width="150"  editor="select" edited="false" codeType="EAD014" dataIndex="ead014" hidden="true" />
				<odin:gridColumn header="摘要" width="150"  dataIndex="aae013"  />
				<odin:gridColumn header="收支日期" width="50" renderer="renderDigest" align="center" dataIndex="ead131"  />
				<odin:gridColumn header="支付开户银行" renderer="renderDigest" width="55" dataIndex="aae008"/>
				<odin:gridColumn header="支付帐号" renderer="renderDigest" width="50"  dataIndex="aae010"  />
				<odin:gridColumn header="支付帐户名称" renderer="renderDigest" width="50"  dataIndex="aae009"  />
				<odin:gridColumn header="收支标记" editor="select" edited="false" codeType="EAD130"
					width="50"  dataIndex="ead130"  />
				<odin:gridColumn header="经办人" width="50" dataIndex="aae011"
					 hidden="true"  />
				<odin:gridColumn header="经办日期" width="50" dataIndex="aae036"
					renderer="renderDigest" hidden="true" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>
<div id="div_grid2"></div>
<odin:toolBar property="myToolBar2">
  <odin:separator />
  <odin:buttonForToolBar text="全部取消" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="全部清除" handler="doRemoveAll"></odin:buttonForToolBar>
</odin:toolBar>  
 		<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead040" codeType="EAD040"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead014" codeType="EAD014"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead130" codeType="EAD130"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="ad13lists"  title="制作凭证的数据" width="790"
			height="180" applyTo="div_grid2" topBarId="myToolBar2" rowDbClick="doRowRemove"  >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead028" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="ead041" type="float" />
				<odin:gridDataCol name="ead040" />
				<odin:gridDataCol name="ead014"/>
				<odin:gridDataCol name="aae013" />
				<odin:gridDataCol name="ead131" type="date"/>
				<odin:gridDataCol name="aae008"    />
				<odin:gridDataCol name="aae010" />
				<odin:gridDataCol name="aae009" />
				<odin:gridDataCol name="ead130"/>
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="aae036" type="date" isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="yes" header="财务实收实付ID" align="center"
					width="30" dataIndex="ead028" hidden="true" />
				<odin:gridColumn header="业务类型" editor="select" edited="false"
					codeType="AAA121" width="60" dataIndex="aaa121"  />
				<odin:gridColumn header="记账金额" width="40" align="center"
					dataIndex="ead041" />
				<odin:gridColumn header="收支方式" width="45" required="true" dataIndex="ead040" editor="select" edited="false" codeType="EAD040"/>
				<odin:gridColumn header="社保帐户" width="150"  editor="select" edited="false" codeType="EAD014" dataIndex="ead014" hidden="true" />
				<odin:gridColumn header="备注" width="150"  dataIndex="aae013"  />
				<odin:gridColumn header="收支日期" width="50" renderer="renderDigest" align="center" dataIndex="ead131"  />
				<odin:gridColumn header="支付开户银行" renderer="renderDigest" width="55" dataIndex="aae008"/>
				<odin:gridColumn header="支付帐号" renderer="renderDigest" width="50"  dataIndex="aae010"  />
				<odin:gridColumn header="支付帐户名称" renderer="renderDigest" width="50"  dataIndex="aae009"  />
				<odin:gridColumn header="收支标记" editor="select" edited="false" codeType="EAD130"
					width="50"  dataIndex="ead130"  />
				<odin:gridColumn header="经办人" width="50" dataIndex="aae011"
					 hidden="true"  />
				<odin:gridColumn header="经办日期" width="50" dataIndex="aae036"
					renderer="renderDigest" hidden="true" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>
</odin:form>		
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){			
	odin.loadDataForSelectStore('ead005','EAD005',MDParam.param1,null);
	setTimeout(Ext.getCmp('mygroupBox2').hide(),100);
	if(MDParam.param2=='I' ){
		//odin.setSelectValue('ead005','001');
		odin.setSelectValue('ead005','700');
	}else if(MDParam.param2=='K'){
		odin.setSelectValue('ead005','201');
	}else if(MDParam.param2=='T'){
	   // odin.setSelectValue('ead005','812');
	   odin.setSelectValue('ead005','701');
	}else if(MDParam.param2=='L'){
	    odin.setSelectValue('ead005','702');
	}else if(MDParam.param2=='M'){
	    odin.setSelectValue('ead005','703');
	}else if(MDParam.param2=='J'){
	    odin.setSelectValue('ead005','706');
	}
	else if(MDParam.param2=='F'){
		odin.setSelectValue('ead005','004');
	}
	else if(MDParam.param2=='C'){
		odin.setSelectValue('ead005','008');
	}
	else if(MDParam.param2=='D'){
		odin.setSelectValue('ead005','009');
	}
});
</script>

</body>
</html>
<tags:SysCalControl/>

