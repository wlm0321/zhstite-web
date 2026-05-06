<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>疾病基本信息通用查询</title>
<odin:head/>
</head>

<script type="text/javascript">
<!--
	window.returnValue=null;
	function query(){
	    if(document.all.aka122.value=='1'){
			var querySQL="select a.aka120,a.aka121,a.aka122,a.aka020,a.aka021 from ka06 a where 1=1 ";
			if(document.all.aka120.value){
				querySQL=querySQL+" and a.aka120='"+document.all.aka120.value+"'";
			}
			if(document.all.aka121.value){
				querySQL=querySQL+" and a.aka121 like '%"+document.all.aka121.value+"%'";
			}
			
			if(document.all.aka020.value){
				querySQL=querySQL+" and a.aka020 like '%"+document.all.aka020.value.toUpperCase()+"%'";
			}
			if(document.all.aka021.value){
				querySQL=querySQL+" and a.aka021 like '%"+document.all.aka021.value.toUpperCase()+"%'";
			}
			if(document.all.flag.value=='1'){
				querySQL=querySQL+" and trim(a.aka035)='0'";
			}
		} else if(document.all.aka122.value=='2'){
			var querySQL="select a.aka035 aka120,a.eke070 aka121,'' aka122,'' aka020,'' aka021 from ka08 a where eke071 In ('1','4') and aae100='1' ";
			if(document.all.aka120.value){
				querySQL=querySQL+" and a.aka035='"+document.all.aka120.value+"'";
			}
			if(document.all.aka121.value){
				querySQL=querySQL+" and a.eke070 like '%"+document.all.aka121.value+"%'";
			}
		} else {
			var querySQL="select a.aka035 aka120,a.eke070 aka121,'' aka122,'' aka020,'' aka021 from ka08 a where eke071 = '8' and aae100='1' ";
			if(document.all.aka120.value){
				querySQL=querySQL+" and a.aka035='"+document.all.aka120.value+"'";
			}
			if(document.all.aka121.value){
				querySQL=querySQL+" and a.eke070 like '%"+document.all.aka121.value+"%'";
			}
		}
		odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"});
	}
	function query1(){
	// 特殊病 标志  tsbflag
     document.all.tsbflag.value="1";
	 var aae031='<%=request.getParameter("d")%>';
	 var aae031a= aae031.replace("-","");
	 var aae031b= aae031a.replace("-","");
	 
		var querySQL=" select b.aka120,b.aka121  ,c.aaz107,c.aae044 from kc41 a ,kc47 b,kb01 c where b.aaz107=c.aaz107 and a.aka083='33'  and a.aae016='1' and a.aaz267=b.aaz267 and a.aac001="+'<%=request.getParameter("a")%>'
		+"and  a.aae031>="+aae031b;
		querySQL += " union all ";
		querySQL += " select b.aka120,b.aka121  ,c.aaz107,c.aae044 from kc41 a ,kc66 b,kb01 c where b.aaz107=c.aaz107 and a.aka083='37'  and a.aae016='1' and a.aaz267=b.aaz267 and a.aac001="+'<%=request.getParameter("a")%>'
		+"and  a.aae031>="+aae031b;
	
		odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"});

	
	}
	function doDbClick(){
		var grid=Ext.getCmp('queryList');
		var record=grid.getSelectionModel().getSelections()[0];
		//alert(record.data.aka120);
		if(record){
			window.returnValue=record.data;
		}else{
			window.returnValue=null;
		}
		window.close();
	}
	
	function cancel(){
		window.returnValue=null;
		window.close();
	}
//-->
</script>

<body>
<odin:base>
<odin:groupBox title="查询条件">
	<table align="center" width="100%" >
	<odin:tabLayOut/>
	<tr>
		<odin:textEdit property="aka120" label="病种编码"/>
		<odin:textEdit property="aka121" label="病种名称"/>
		<odin:select property="aka122" label="病种分类" codeType="AKA122" value="1"/>
	</tr>
	<tr>
		<odin:textEdit property="aka020" label="拼音助记码"/>
		<odin:textEdit property="aka021" label="五笔助记码"/>
		 <odin:hidden property="tsbflag"/>
	</tr>
	</table>
</odin:groupBox>
<odin:hidden property="flag" value='<%=request.getParameter("a")%>'/>
<odin:gridSelectColJs name="aka122" codeType="AKA122"/>
<odin:gridWithPagingTool property="queryList" title="查询结果" pageSize="102" isFirstLoadData="false" rowDbClick="doDbClick" autoFill="true" forceNoScroll="false" 
	width="780" height="310" counting="true" url="/common/pageQueryAction.do?method=query">
	<odin:gridJsonDataModel id="aka120" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aka120" />
	  	<odin:gridDataCol name="aka121"/>
	  	<odin:gridDataCol name="aka122"/>
	  	<odin:gridDataCol name="aka020"/>
	  	<odin:gridDataCol name="aaz107"/>
	   	<odin:gridDataCol name="aae044"/>
	  	<odin:gridDataCol name="aka021" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="病种编码" dataIndex="aka120" />
		<odin:gridColumn  header="病种名称" dataIndex="aka121" width="100"/>
		<odin:gridColumn  header="病种分类" dataIndex="aka122" editor="select" codeType="AKA122"/>
	  	<odin:gridColumn  header="拼音助记码" dataIndex="aka020" />
	  	<odin:gridColumn  header="为特殊病弹出医院用" hidden="true"  dataIndex="aaz107" />
	  	<odin:gridColumn  header="为特殊病弹出医院用" hidden="true"  dataIndex="aae044" />
	  	<odin:gridColumn  header="五笔助记码" dataIndex="aka021" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
<table width="100%">
	<tr><td align="center">
		<table>
   			<tr>
    			<td width="60"><odin:button text="查询" handler="query"/></td>
    			<td width="60"><odin:button text="确定" handler="doDbClick"/></td>
    			<td width="60"><odin:button text="取消" handler="cancel"/></td>
  			</tr>
  		</table>
  	</td></tr>
</table> 
<script>
      Ext.onReady(function(){
	 
	if('<%=request.getParameter("b")%>'=="15"){
 
	query1();
	}
	});
</script>
</odin:base>
</body>
</html>

