<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>异地基金转入明细</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="fundTransInDetailStub.js"></script>
<body>
<odin:base>
<odin:groupBox title="查询条件" width="100%">
			<table border="0" id="myform" align="center" width="101%">
			   <tr>
			     <odin:textEdit property="aac003" label="姓名" width="130" />  
				 <odin:select property="ead134" label="转入类型" width="130" value="2003" codeType="EAD134" />
				 <odin:select property="ead164" label="业务已处理标记" width="130"  codeType="EAD164" value="0"/>
			   </tr>
			</table>
		</odin:groupBox>
<odin:gridSelectColJs name="ead134" codeType="EAD134" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead164" codeType="EAD164" ></odin:gridSelectColJs>
<odin:editgrid property="fund" width="694" height="360"   autoFill="false" rowDbClick="getEad137">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135" /> 
	  <odin:gridDataCol name="ead041"/>
	  <odin:gridDataCol name="ead041_s"/> 
	  <odin:gridDataCol name="ead138"/>
	  <odin:gridDataCol name="ead134" />
	  <odin:gridDataCol name="ead137" />
	  <odin:gridDataCol name="ead164" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridColumn  id="yes" header="姓名" width="80"  edited="false" dataIndex="aac003" />
	  <odin:gridColumn  header="身份证号码" width="120" dataIndex="aae135"  edited="false"/>
	  <odin:gridColumn  header="记账金额" width="80" dataIndex="ead041" edited="false"/>
	  <odin:gridColumn  header="明细金额" width="80" dataIndex="ead041_s"  edited="false"/>
	  <odin:gridColumn  header="转入机构" width="110" dataIndex="ead138"  edited="false"/>
	  <odin:gridColumn  header="转入类型" width="90" dataIndex="ead134" editor="select" codeType="EAD134" edited="false"/>
	  <odin:gridColumn  header="基金转入明细ID" width="60" dataIndex="ead137" hidden="true" edited="false"/>
	  <odin:gridColumn  header="业务已处理标记" width="100" dataIndex="ead164" editor="select" codeType="EAD164" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<table border="0" id="myform1" align="center" width="102%"  cellpadding="0" cellspacing="0">
    <tr align="center">
        <td width="30%"></td>
        <td><odin:button text="&nbsp查询&nbsp" handler="query"/></td>
        <td><odin:button text="&nbsp关闭&nbsp" handler="windowClose"/></td>
        <td width="30%"><odin:checkbox label="只转关系" property="checkflag" onclick="changeCheck()"/></td>
    </tr> 
</table>
</odin:base>
<script>
  function query(){
      var ead164=document.all.ead164.value;
      var aaa121="";
      var aac003=document.all.aac003.value;
      var ead134=document.all.ead134.value;
	  fundTransInDetail(ead134,aaa121,ead164,aac003,fundTransInDetailSuccess,fundTransInDetailFail);
  }
  function windowClose(){
      window.close();
  }
  Ext.onReady(function(){
      var ead164="0";//业务未处理
      var aaa121="";
      var aac003=window.dialogArguments;
      var ead134=document.all.ead134.value;
      document.all.aac003.value=aac003;
	  fundTransInDetail(ead134,aaa121,ead164,aac003,fundTransInDetailSuccess,fundTransInDetailFail);		
  });
  function fundTransInDetailSuccess(response){
  		var fundStore=Ext.getCmp("fund").store;
  		var fundData=new Array();
  		if(response.data!=null){
	  		for(var i=0;i<response.data.length;i++){
	  			fundData[i]=new Ext.data.Record({});
	            fundData[i].data.aac003=response.data[i].dto.aac003;	
	  			fundData[i].data.aae135=response.data[i].dto.aae135;	
	  			fundData[i].data.ead041=response.data[i].ead041;
	  			fundData[i].data.ead041_s=response.data[i].dto.ead041_s;
	  			fundData[i].data.ead138=response.data[i].ead138;
	  			fundData[i].data.ead134=response.data[i].ead134;
	  			fundData[i].data.ead164=response.data[i].dto.ead164;
	  			fundData[i].data.ead137=response.data[i].dto.ead137;
	  		}  		
	  		fundStore.removeAll();
	  		fundStore.add(fundData);  
  		}else{
  		    fundStore.removeAll();
  		}	    
  }
  function fundTransInDetailFail(response){
      odin.showErrorMessage(response);
  } 
  //////////////////获取业务的操作日志////////////////////////////
  function getEad137(grid,rowIndex,e){
        var record=new Array();
        record[0]=grid.store.data.itemAt(rowIndex).get('ead137');
        record[1]=grid.store.data.itemAt(rowIndex).get('ead041_s');
		window.returnValue=record;		
		window.self.close();
  }
  
   ///////////////////更改财务异地基金转入事件明细ID///////////////////////////////
   var num=1,check=false;
   function changeCheck(){
	   num++;
	   if(num%2==0){
          var record=new Array();
          record[0]="0";
          record[1]="0";	   
	      window.returnValue=record;
	      window.self.close();
	   }
	   
   }
</script>
</body>
</html>

