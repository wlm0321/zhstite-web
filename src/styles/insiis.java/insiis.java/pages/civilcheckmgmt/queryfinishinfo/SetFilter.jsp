<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>批量调整查询</title>
<odin:head/>

<script type="text/javascript" src="SetFilter.js"></script>
<script type="text/javascript" src="patchUpSQLStub.js"></script>
<script type="text/javascript" src="queryCodeTypeStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true"  fn="doCreate"></odin:keyMapItem>
	<odin:keyMapItem key="N" alt="true"  fn="doAdd" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<table width="100%">
	<tr>
		<td width="750">
			<odin:toolBar property="myToolBar">
		 		<odin:fill></odin:fill>	
		 		<odin:buttonForToolBar text="增加(<U>N</U>)" handler="doAdd" iconCls="iconToolBarBtnAdd"/>
		 		<odin:separator />
		 		<odin:buttonForToolBar text="确定(<U>Q</U>)" handler="doCreate"  iconCls="iconToolBarBtnQuery" isLast="true" />
			</odin:toolBar>

			<odin:gridSelectColJs name="lbrackrt" codeType="LBRACKET" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="rbracket" codeType="RBRACKET" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="operator" codeType="OPERATOR" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="logic" codeType="LOGIC" ></odin:gridSelectColJs>   
			<odin:gridSelectColJs name="field" codeType="FIELD" ></odin:gridSelectColJs> 
			
			
			<odin:gridSelectColJs name="AAB301" codeType="AAB301" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="EAB009" codeType="EAB009" ></odin:gridSelectColJs> 
			<odin:gridSelectColJs name="EAB030" codeType="EAB030" ></odin:gridSelectColJs> 
			<odin:gridSelectColJs name="HKC009" codeType="HKC009" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="HKC010" codeType="HKC010" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="HKC012" codeType="HKC012" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="HKC013" codeType="HKC013" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="HKC015" codeType="HKC015" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="HKC187" codeType="HKC187" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="HKC023" codeType="HKC023" ></odin:gridSelectColJs>
			
			<odin:gridSelectColJs name="AAC004" codeType="AAC004" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="HKC027" codeType="HKC027" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="HKC028" codeType="HKC028" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="HKC029" codeType="HKC029" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="HKC030" codeType="HKC030" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="HKC032" codeType="HKC032" ></odin:gridSelectColJs>
			<odin:gridSelectColJs name="AAC011" codeType="AAC011" ></odin:gridSelectColJs>
			<odin:editgrid property="list" topBarId="myToolBar" title="查询条件" sm="row" width="750" height="300" beforeedit="filterfield">
				<odin:gridJsonDataModel>
					<odin:gridDataCol name="lbrackrt" />
					<odin:gridDataCol name="field" />
					<odin:gridDataCol name="operator" />
				  	<odin:gridDataCol name="value"/>
				  	<odin:gridDataCol name="values"/>
				  	<odin:gridDataCol name="rbracket"/>
				  	<odin:gridDataCol name="logic" />
				  	<odin:gridDataCol name="aaa100" />
				  	<odin:gridDataCol name="aaaa" isLast="true"/>
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>	
					<odin:gridColumn  header="左括号" dataIndex="lbrackrt" editor="select" edited="false" codeType="LBRACKET" width="80"/>
					<odin:gridColumn  header="条件" dataIndex="field" editor="select" edited="false" codeType="FIELD" width="300" editorId="field_filter"/>
					<odin:gridColumn  header="运算符" dataIndex="operator" editor="select" edited="false" codeType="OPERATOR" width="100"/>
					<odin:gridColumn  header="值(代码)" dataIndex="value" editor="text" edited="false" width="130" hidden="true"/>
					<odin:gridColumn  header="值" dataIndex="values" editor="text" edited="false" width="130"/>
					<odin:gridColumn  header="右括号" dataIndex="rbracket" editor="select" edited="false" codeType="RBRACKET" width="80" />
					<odin:gridColumn  header="逻辑符" dataIndex="logic" editor="select" edited="false" codeType="LOGIC" width="100"/>
					<odin:gridColumn  header="" dataIndex="aaa100" width="100" editor="text" hidden="true"/>
					<odin:gridColumn  header="操 作" renderer="doOption" dataIndex="aaaa" width="100" editor="text" isLast="true"/>
				</odin:gridColumnModel>
				<odin:gridJsonData>
					{
				 		data:[]	
					}
				</odin:gridJsonData>
			</odin:editgrid>
		</td>
	</tr>
	<tr>
		<td width="750">
			<odin:groupBox title="增加/修改查询条件" >
		   	<table  id="aaa" style="display: none;" width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>	   				
		   		<tr>
		   			<odin:select property="field" label="条件" codeType="FIELD" onchange="fieldChange"/>
		   			<odin:select property="operator" label="运算符" codeType="OPERATOR" />
		   			<td></td><td></td>
		   		</tr>
		   		<tr>
		   			<td colspan="6">	
		   		 		<table id="ccc" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:textEdit property="value" label="&nbsp;&nbsp;值&nbsp;&nbsp;" width="180"/>
		   						<td></td><td></td>
		   						<td></td><td></td>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   		<tr>
		   			<td colspan="6">	
		   		 		<table id="ddd" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="values" label="&nbsp;&nbsp;值&nbsp;&nbsp;"/>
		   						<td></td><td></td>
		   						<td></td><td></td>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   		<tr>
		   			<odin:select property="lbrackrt" label="左括号" codeType="LBRACKET" />
		   			<odin:select property="rbracket" label="右括号" codeType="RBRACKET" />
		   			<odin:select property="logic" label="逻辑符" codeType="LOGIC" />
		   		</tr>
		   		<tr>
		   			<td colspan="6" rowspan="2" align="center">
		   				<table>
		   					<tr>
		   						<td>
		   							&nbsp;&nbsp;&nbsp;&nbsp;
		   						</td>
		   						<td align="center" >
		   							<odin:button text="&nbsp;&nbsp;确&nbsp;&nbsp;定&nbsp;&nbsp;" handler="doConfirm"/>
		   						</td>
		   					</tr>
		   				</table>
		   			</td>
		   		</tr>
		   </table>
		</odin:groupBox>
	  </td>	
	</tr>	
	<tr>
		<td>
			<div style="color:red;font-size:12">&nbsp; * 注意: 1.日期型值的格式为“yyyyMMdd”</div>
		</td>
	</tr>
	<tr>
		<td width="750">
			<odin:groupBox title="SQL条件" >
		   	<table  id="bbb" style="display: none;" width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>	   			
		   		<tr>
		   			<td colspan="4" rowspan="2">
		   				<odin:textarea property="eae031" label="SQL条件" rows="4" cols="100"/>
		   			</td>
		   			<td colspan="2" rowspan="2">
		   				<table>
		   					<tr>
		   						<td>
		   							&nbsp;&nbsp;&nbsp;&nbsp;
		   						</td>
		   						<td align="center" >
		   							<odin:button text="&nbsp;查&nbsp;询&nbsp;" handler="doExec"/>
		   						</td>
		   					</tr>
		   				</table>
		   			</td>
		   		</tr>
		   </table>
		</odin:groupBox>
	  </td>	
	</tr>	

<odin:hidden property="eae003"/><!-- 待遇类别 -->	
<odin:hidden property="aaa100"/><!-- 代码类别 -->	
<odin:hidden property="array"/><!-- 代码类别 -->	

</table>
	
<script>

	Ext.onReady(function(){
		document.all.eae003.value='<%=request.getParameter("eae003")%>';
		
		var oweData = window.dialogArguments;
		//alert(oweData);
		if(oweData==null||oweData.length == 0){
			return;
		}
		
		var oweStore=Ext.getCmp("list").store;
  		var listData=new Array(oweData.length);	
  		for(i=0;i<oweData.length;i++){
            listData[i] = new Ext.data.Record({});
            listData[i].data.lbrackrt=oweData[i].data.lbrackrt;
	  		listData[i].data.field=oweData[i].data.field;
	  		listData[i].data.operator=oweData[i].data.operator;
	  		listData[i].data.value=oweData[i].data.value;
	  		listData[i].data.values=oweData[i].data.values;
	  		listData[i].data.rbracket=oweData[i].data.rbracket;
	  		listData[i].data.logic=oweData[i].data.logic;	
	  		listData[i].data.aaa100=oweData[i].data.aaa100;	
	  		listData[i].data.aaaa=oweData[i].data.aaaa;		
        }
      
		oweStore.removeAll();
  		oweStore.add(listData);		
  
	});


	function doExec(){
		var eae031 = document.all.eae031.value;
		var benefitListStore=Ext.getCmp("list").store;
		var listData=new Array();
 		for(i=0;i<benefitListStore.data.length;i++){  
  			listData[i]=new Ext.data.Record({});
	  		listData[i].data.lbrackrt=benefitListStore.data.itemAt(i).get('lbrackrt');
	  		listData[i].data.field=benefitListStore.data.itemAt(i).get('field');
	  		listData[i].data.operator=benefitListStore.data.itemAt(i).get('operator');
	  		listData[i].data.value=benefitListStore.data.itemAt(i).get('value');
	  		listData[i].data.values=benefitListStore.data.itemAt(i).get('values');
	  		listData[i].data.rbracket=benefitListStore.data.itemAt(i).get('rbracket');
	  		listData[i].data.logic=benefitListStore.data.itemAt(i).get('logic');	
	  		listData[i].data.aaa100=benefitListStore.data.itemAt(i).get('aaa100');	
	  		listData[i].data.aaaa=benefitListStore.data.itemAt(i).get('aaaa');		
		}
		
		var dto = {};
		dto.eae031 = eae031;
		dto.listData = listData;
		
		//alert(dto.listData);
		
		window.returnValue=dto;
		window.close();
	}
	
	function cancel(){
		window.returnValue=null;
		window.close();
	}
	
	
</script>

</odin:base>
</body>
</html>

