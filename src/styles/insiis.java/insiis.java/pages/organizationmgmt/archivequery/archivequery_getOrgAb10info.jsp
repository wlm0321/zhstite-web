<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<odin:head/>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位应征明细</title>
<script type="text/javascript" src="getOrgFundInfoByEad001Stub.js"></script>
</head>
<body>
<odin:base>
<odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae078" codeType="AAE078"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
<odin:editgrid property="grid4"  title="单位缴费信息"
		width="784" height="388" autoFill="false" counting="true" grouping="true" groupCol="year" rowDbClick="getOrgFundInfoByEaz058">
		<odin:gridJsonDataModel>
		    <odin:gridDataCol name="year"/>
		    <odin:gridDataCol name="aab001"/>
		    <odin:gridDataCol name="aab004"/>
		    <odin:gridDataCol name="ead001"/>
			<odin:gridDataCol name="aab033"/>
			<odin:gridDataCol name="aab119"/>
			<odin:gridDataCol name="aae020"/>
			<odin:gridDataCol name="aae022"/>
			<odin:gridDataCol name="aae024"/>
			<odin:gridDataCol name="aae026"/>
			<odin:gridDataCol name="aae028"/>
		    <odin:gridDataCol name="eaz058"/>
		    <odin:gridDataCol name="ezd001"/>
		    <odin:gridDataCol name="aae140"/>
		    <odin:gridDataCol name="aae002"/>
		    <odin:gridDataCol name="aaa121"/>
		    <odin:gridDataCol name="eaz035"/>
			<odin:gridDataCol name="aae078" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="年度" width="100" hidden="true"
				dataIndex="year" edited="false"/>	
			<odin:gridColumn header="单位编码" width="100" dataIndex="aab001"
				edited="false"/>
			<odin:gridColumn header="单位名称" width="100" dataIndex="aab004"
				edited="false" />
			<odin:gridColumn header="财务应征应付ID" width="100" dataIndex="ead001"
				edited="false" hidden="true"/>
			<odin:gridColumn header="业务期" width="100" dataIndex="aae002"
				edited="false"/>
            <odin:gridColumn header="业务类型" width="100" dataIndex="aaa121"  codeType="AAA121" editor="select"
				edited="false"/>	
		    <odin:gridColumn  header="险种类型" width="100" editor="select" codeType="AAE140"
				dataIndex="aae140" edited="false"/>	
			<odin:gridColumn  header="特殊标志" width="100" editor="select" codeType="EZD001"
				dataIndex="ezd001" edited="false"/>
			<odin:gridColumn header="缴费结算单ID" width="100" dataIndex="eaz058"
				edited="false"/>
		    <odin:gridColumn header="结算凭证号" width="100" dataIndex="eaz035"
				edited="false"/>
			<odin:gridColumn  header="征收方式" width="100" editor="select" codeType="AAB033"
				dataIndex="aab033" edited="false"/>
			<odin:gridColumn header="应征人数" width="100" dataIndex="aab119" countType="sum" summaryRenderer="odin.defaultSumRender" 
				edited="false" />
			<odin:gridColumn header="单位应缴金额" width="100" dataIndex="aae020" countType="sum" summaryRenderer="odin.defaultSumRender" 
				edited="false" />
			<odin:gridColumn header="个人应缴金额" width="100" dataIndex="aae022" countType="sum" summaryRenderer="odin.defaultSumRender" 
				edited="false" />
			<odin:gridColumn header="财政应拨款金额" width="100" dataIndex="aae024" countType="sum" summaryRenderer="odin.defaultSumRender" 
				edited="false" />
			<odin:gridColumn header="个人账户应缴统筹金额" width="100" hidden="true" dataIndex="aae026" countType="sum" summaryRenderer="odin.defaultSumRender" 
				edited="false" />
			<odin:gridColumn header="其他来源二应缴金额" width="100" hidden="true" dataIndex="aae028" countType="sum" summaryRenderer="odin.defaultSumRender" 
				edited="false" />
			<odin:gridColumn header="足额到账标志" width="150" dataIndex="aae078"  codeType="AAE078" editor="select"
				edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
	</odin:editgrid>
<script>
	Ext.onReady(function(){
	    var ead001='<%=request.getParameter("ead001") %>';
	    var aaa121='<%=request.getParameter("aaa121") %>';
        if(ead001!="null"&&ead001!=""){
	        getOrgFundInfoByEad001(ead001,aaa121,getOrgFundInfoByEad001Success,failfun);	
	    }	
	});
    //////////////////////获取单位应征明细回调成功///////////////////////////////////////
    function getOrgFundInfoByEad001Success(response){
    	 var ab10Store=Ext.getCmp("grid4").store;
	  	 var ab10Data=new Array(response.data.length);
	  	 for(var i=0;i<response.data.length;i++){
  			ab10Data[i]=new Ext.data.Record({});
  			ab10Data[i].data.year=response.data[i].year;
  			ab10Data[i].data.aab001=response.data[i].aab001;
  			ab10Data[i].data.aab004=response.data[i].aab004;
  			ab10Data[i].data.ead001=response.data[i].ead001;
  			ab10Data[i].data.aae002=response.data[i].aae002;
  			ab10Data[i].data.aaa121=response.data[i].aaa121;
  			ab10Data[i].data.aae140=response.data[i].aae140;
  			ab10Data[i].data.eaz058=response.data[i].eaz058;
  			ab10Data[i].data.aab033=response.data[i].aab033;
  			ab10Data[i].data.aab119=response.data[i].aab119;
  			ab10Data[i].data.aae020=response.data[i].aae020;
  			ab10Data[i].data.aae022=response.data[i].aae022;
  			ab10Data[i].data.aae024=response.data[i].aae024;
  			ab10Data[i].data.aae026=response.data[i].aae026;
  			ab10Data[i].data.aae028=response.data[i].aae028;
  			ab10Data[i].data.ezd001=response.data[i].ezd001;
  			ab10Data[i].data.aae078=response.data[i].aae078;
  			ab10Data[i].data.eaz035=response.data[i].eaz035;
          }      			
  		 ab10Store.removeAll();
  		 ab10Store.add(ab10Data);  		
    }
    ///////////////////////回调失败//////////////////////////////////////
    function failfun(response){
    	odin.showErrorMessage(response);
    }
    /////////////////获取个人应征明细回调成功///////////////////////////////////////
    function getOrgFundInfoByEaz058(grid,rowIndex,e){
    	var eaz058=grid.store.data.itemAt(rowIndex).get("eaz058");
    	var ead001=grid.store.data.itemAt(rowIndex).get("ead001");
    	var eaz035=grid.store.data.itemAt(rowIndex).get("eaz035");
    	if((ead001!="null"&&ead001!="")||(eaz058!="null"&&eaz058!="")||(eaz035!="null"&&eaz035!="")){
    		window.showModalDialog(contextPath+"/pages/organizationmgmt/archivequery/archivequery_orgcollectinfo.jsp?ead001="+ead001+"&eaz058="+eaz058+"&eaz035="+eaz035,null,"help:no;status:no;dialogWidth:50;dialogHeight:28");
    	}
    }
</script>
</odin:base>
</body>
</html>

