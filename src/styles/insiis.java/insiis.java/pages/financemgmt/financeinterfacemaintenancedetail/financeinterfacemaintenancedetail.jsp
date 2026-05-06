<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>


<html>
<head>
<title>财务业务接口参数明细定义</title>
<odin:head/>
<script type="text/javascript" src="queryAd05Stub.js"></script>
</head>
<odin:MDParam></odin:MDParam>
<body>
<%
String ead002 = request.getParameter("ead002");
%>
<odin:base>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/financeinterfacemaintenance/SaveAndUpdateAd05Action.do?method=saveAndUpdateAd05" method="post">
<odin:hidden property="ead002" value="<%=ead002%>"/>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>
  <odin:buttonForToolBar text="增加明细" iconCls="add"  handler="add" icon="../../../basejs/ext/resources/images/default/dd/drop-no.gif" cls="x-btn-text-icon" isLast="true" tooltip="增加行数据"></odin:buttonForToolBar>
</odin:toolBar>
<odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead162" codeType="EAD162" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead163" codeType="EAD163" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead022" codeType="EAD022" ></odin:gridSelectColJs>
<odin:editgrid topBarId="myToolBar" clicksToEdit="2" pageSize="15" property="ad05List" autoFill="true"  title="财务业务接口参数明细定义"  width="950" height="400" >
<odin:gridJsonDataModel id="ead020" root="data" totalProperty="totalCount" />
<odin:gridJsonDataModel>
  <odin:gridDataCol name="ead020"/>  
  <odin:gridDataCol name="ead002"/>
  <odin:gridDataCol name="ead021"/>
  <odin:gridDataCol name="ead022"/>
  <odin:gridDataCol name="ead023" type="int" />
  <odin:gridDataCol name="ead024"/>
  <odin:gridDataCol name="ead025"/>
  <odin:gridDataCol name="ead026"/>
  <odin:gridDataCol name="aae100" /> 
  <odin:gridDataCol name="ead162"   />
  <odin:gridDataCol name="eae016"  />
  <odin:gridDataCol name="ead163"  isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn/>
  <odin:gridColumn id="yes" header="接口参数明细ID" dataIndex="ead020" width="40"  align="center" hidden="true" />
  <odin:gridColumn  header="接口参数ID" dataIndex="ead002" width="40"  hidden="true" align="center" />
  <odin:gridColumn  header="参数明细名称" dataIndex="ead021" width="60" editor="text" required="true" />
  <odin:gridColumn  header="中文说明" dataIndex="eae016" width="80" editor="text"  />
  <odin:gridColumn  header="参数类型"  dataIndex="ead022" width="60" editor="select" codeType="EAD022"  align="center" required="true"/>
  <odin:gridColumn  header="长度"  dataIndex="ead023" width="40" editor="number"  align="center" renderer="renderDigest"/>
  <odin:gridColumn  header="参数校验规则" dataIndex="ead024" width="100" hidden="true" editor="text"  />
  <odin:gridColumn  header="校验出错返回值" dataIndex="ead025" width="20" hidden="true" editor="text"  />
  <odin:gridColumn  header="校验出错返回信息" dataIndex="ead026" width="80" hidden="true" editor="text"  />
  <odin:gridColumn  header="有效标记" dataIndex="aae100" width="40" editor="select" codeType="AAE100" required="true"  align="center" />
  <odin:gridColumn  header="参数序号" dataIndex="ead162"  width="30" editor="select" codeType="EAD162" align="center" />
  <odin:gridColumn  header="可空标志" dataIndex="ead163" width="40" editor="select" codeType="EAD163" align="center"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
 {
        data:[]   
 } 
</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
<br>
<table width="100%">
	<tr><td align="center">
		<table>
   			<tr>
    			<td width="60"><odin:button text="保存" handler="save"/></td>
    			<td width="60"><odin:button text="取消" handler="cancel"/></td>
  			</tr>
  		</table>
  	</td></tr>
</table> 
</odin:base>
<script type="text/javascript">
var ead002 = document.all.ead002.value;
if(ead002==null || ead002=='' || ead002==0){
	alert('没有财务业务接口参数定义,不能定义财务业务接口参数明细');
	window.close();
}else{
	queryAd05(ead002,queryAd05Success,null);
}

function queryAd05Success(response){
	var ad05Store = Ext.getCmp("ad05List").store;
		if (response.data != null && response.data !='') {
			var ad05Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad05Data[i] = new Ext.data.Record({});
				ad05Data[i].data.ead020 = response.data[i].ead020;
				ad05Data[i].data.ead002 = response.data[i].ead002;
				ad05Data[i].data.ead021 = response.data[i].ead021;
				ad05Data[i].data.ead022 = response.data[i].ead022;
				ad05Data[i].data.ead023 = response.data[i].ead023;
				ad05Data[i].data.ead024 = response.data[i].ead024;
				ad05Data[i].data.ead025 = response.data[i].ead025;	
				ad05Data[i].data.ead026 = response.data[i].ead026;
				ad05Data[i].data.aae100 = response.data[i].aae100;
				ad05Data[i].data.ead162 = response.data[i].ead162;
				ad05Data[i].data.eae016 = response.data[i].eae016;
				ad05Data[i].data.ead163 = response.data[i].ead163;	
			}
			ad05Store.removeAll();
			ad05Store.add(ad05Data);
		}else{
			ad05Store.removeAll();		
		}
}

function add(){
	var ead002 = document.all.ead002.value;
 odin.addGridRowData('ad05List',
 {ead020:'0',ead002:ead002,ead021:'',ead022:null,ead023:'',ead024:'',ead025:'',ead026:''
 ,aae100:'1',ead162:'1',eae016:'',ead163:'1'});
 }
 
 function save(){
 	for(i=0;i<Ext.getCmp('ad05List').store.getCount();i++){
 	  var ead020 = Ext.getCmp('ad05List').store.getAt(i).get('ead020');
 	  var ead002 = Ext.getCmp('ad05List').store.getAt(i).get('ead002');
 	  var ead021 = Ext.getCmp('ad05List').store.getAt(i).get('ead021');
 	  var ead022 = Ext.getCmp('ad05List').store.getAt(i).get('ead022');
 	  var aae100 = Ext.getCmp('ad05List').store.getAt(i).get('aae100');
	  if( ead020 = null || ead020==""){
	  	odin.alert("财务接口参数明细ID不能为空");
       	return false; 
	  }
	  if( ead002 = null || ead002==""){
	  	odin.alert("财务接口参数ID不能为空");
       	return false; 
	  }
	  if( ead021 = null || ead021==""){
	  	odin.alert("参数明细名称不能为空");
       	return false; 
	  }
	  if( ead022 = null || ead022==""){
	  	odin.alert("参数类型不能为空");
       	return false; 
	  }
	  if( aae100 = null || aae100==""){
	  	odin.alert("有效标记不能为空");
       	return false; 
	  }
	}
 	odin.getGridJsonData("ad05List");
	odin.submit(document.f_FinanceInterfaceMaintenanceForm,doSuccess,null);
 }
 
 function doSuccess(rm){
 	odin.alert('保存成功');
 	queryAd05(ead002,queryAd05Success,null);
 }
 
 function cancel(){
 	window.close();
 }
 
 function renderDigest(value, params, record, rowIndex, colIndex, ds){
		if(value==null || value ==0){
			value = '';
		}
    	return value;
	}
	
</script>
</body>
</html>


