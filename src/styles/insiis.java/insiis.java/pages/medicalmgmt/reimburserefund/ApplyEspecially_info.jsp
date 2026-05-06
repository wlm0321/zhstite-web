<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医嘱明细</title>
<odin:head/>
<script type="text/javascript" src="queryItemStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script>
</script>
<odin:tab id="tab" width="98%" height='320'>
   <odin:tabModel>
       <odin:tabItem title="药品费用明细" id="tab1"></odin:tabItem>
       <odin:tabItem title="诊疗费用明细" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1">
     <table><tr><td valign="top"><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab2">
     <table><tr><td valign="top"><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont>   
</odin:tab>
 		<odin:gridSelectColJs name="akc269" codeType="akc269"></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="aka075" codeType="aka075"></odin:gridSelectColJs>
		<odin:editgrid property="grid2" autoFill="false" width="765" height="290" applyTo="gridDiv_grid1">
		<odin:gridDataModel>
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="ake007" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />  
		  <odin:gridDataCol name="ake005" />
		  <odin:gridDataCol name="ake006" />  
		  <odin:gridDataCol name="eke039" />
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069" type="float" />
		  <odin:gridDataCol name="eke022" type="float" />
		  <odin:gridDataCol name="akb081" type="float" isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  header="aac001" dataIndex="aac001" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" width="40" hidden="true"/>
		  <odin:gridColumn  id="yfes" header="医嘱明细序号"  dataIndex="eke057" width="60"/>
		  <odin:gridColumn  header="医嘱日期" dataIndex="ake007" width="60"/>
		  <odin:gridColumn  header="中心编码" dataIndex="ake001" width="60"/>
		  <odin:gridColumn  header="中心名称" dataIndex="ake002" width="60"/>
		  <odin:gridColumn  header="项目编码" dataIndex="ake005" width="60"/>
		  <odin:gridColumn  header="项目名称" dataIndex="ake006" width="60"/>
		  <odin:gridColumn  header="通用名" dataIndex="eke039" width="60"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="40"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="40"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="40"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="eke022" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="akb081" width="60" isLast="true"/>
	
		</odin:gridColumnModel>
		<odin:griddata>
		         {data:[]
			    }
		</odin:griddata>		
		</odin:editgrid>

		<odin:editgrid property="grid3"  width="765" height="290" applyTo="gridDiv_grid2">
		 		<odin:gridDataModel>
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="ake007" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />  
		  <odin:gridDataCol name="ake005" />
		  <odin:gridDataCol name="ake006" />  
		  <odin:gridDataCol name="eke039" />
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069" type="float" />
		  <odin:gridDataCol name="eke022" type="float" />
		  <odin:gridDataCol name="akb081" type="float" isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		   <odin:gridColumn  header="aac001" dataIndex="aac001" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" width="40" hidden="true"/>
		  <odin:gridColumn  id="yfes" header="医嘱明细序号"  dataIndex="eke057" width="60"/>
		  <odin:gridColumn  header="医嘱日期" dataIndex="ake007" width="60"/>
		  <odin:gridColumn  header="中心编码" dataIndex="ake001" width="60"/>
		  <odin:gridColumn  header="中心名称" dataIndex="ake002" width="60"/>
		  <odin:gridColumn  header="项目编码" dataIndex="ake005" width="60"/>
		  <odin:gridColumn  header="项目名称" dataIndex="ake006" width="60"/>
		  <odin:gridColumn  header="通用名" dataIndex="eke039" width="60"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="40"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="40"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="40"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="eke022" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="akb081" width="60" isLast="true"/>
	
	 
		</odin:gridColumnModel>
		<odin:griddata>
		       {data:[]
			    }
		</odin:griddata>		
	</odin:editgrid>
</odin:base>
<script><!--
    var obj = window.dialogArguments;
	Ext.onReady(function(){
	 
			var grid1Store=Ext.getCmp("grid2").store;
			var grid2Store=Ext.getCmp("grid3").store;
			var fyze=0;
			var zffy=0;
			var kbfy=0;
			grid1Store.removeAll();
			grid2Store.removeAll();		 
			grid1Store.add(obj.grid1Data);	 
			grid2Store.add(obj.grid2Data);
			
			
			for(i=0;i<grid1Store.getCount();i++){
	  	    	var rs = grid1Store.getAt(i);
	  	    	fyze=fyze+rs.get('aae019');
	  	       	zffy=zffy+rs.get('eke022');
	  	       	kbfy=kbfy+rs.get('akb081');
	  	    }
	  	    for(j=0;j<grid2Store.getCount();j++){
	  	    	var rs = grid2Store.getAt(j);
	  	    		fyze=fyze+rs.get('aae019');
	  	       	zffy=zffy+rs.get('eke022');
	  	       	kbfy=kbfy+rs.get('akb081');
	  	    }
	  	    document.all.fyze.value=odin.round(fyze,2);
	  	    document.all.zffy.value=odin.round(zffy,2);
	  	    document.all.kbfy.value=odin.round(kbfy,2);
			
			
			
			
			
			
			
			
			

	  	});
</script>
<odin:groupBox title="费用合计">
<table width="98%" >
	<tr>
	<odin:textEdit property="fyze" label="费用总额" readonly="true" ></odin:textEdit>
	<odin:textEdit property="zffy" label="自付金额" readonly="true"  ></odin:textEdit>
	<odin:textEdit property="kbfy" label="可报费用" readonly="true"  ></odin:textEdit>
	</tr>
</table>
</odin:groupBox>
</body>
</html>

