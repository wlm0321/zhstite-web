<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>诊疗目录维护</title>
<odin:head/>
</head>
<odin:MDParam></odin:MDParam>
<body>
<odin:base>
<script>
	var obj = window.dialogArguments;
	function getIme2()
    {	
    	var aka061;
    	aka061=document.all.aka061.value;
    	if(aka061!=""){ 
			getTyIme(aka061,getTyImeSuccess,null);
		}
    }
        function getTyImeSuccess(response){
        document.all.eke039.value=response.data.aka020;
        document.all.eke040.value=response.data.aka021;		
	}
	function checkAae030(obj){
		var ake010_str=document.all.aae030.value;
        if(controlDate(obj,ake010_str.length)==false){
        	document.all.aae030.value="";
        }
	}
		function checkAae031(obj){
		var ake010_str=document.all.aae031.value;
        if(controlDate(obj,ake010_str.length)==false){
        	document.all.aae031.value="";
        }
	}
	 function doSave(){
		alert('按钮单击事件触发！');     
	 }
	 function doInitWin(){
	 
	 	if(obj.biaoji==1){
	 	  document.all.biaoji.value='1';// 修改
			var ake001=obj.ake001;	
			var ake003=obj.ake003;		
			if(ake001!=""){
			var medDTO={}
			medDTO.ake001=ake001;
			medDTO.ake003=ake003;
				medDTO.aaz308=obj.aaz308;	
				findAcountInfo(medDTO,queryMedInfoSuccess,null);
			}
		}else{
		  document.all.biaoji.value='0';
			toNewAdd();
		}
	}
	function queryMedInfoSuccess(response){
		document.all.aaz231.value = response.data.kz05List[0].aaz231;		
		document.all.ake001.value = response.data.kz05List[0].ake001;
	 
		document.all.ake001_o.value=response.data.kz05List[0].ake001; //用于判断重复
		document.all.ake002.value = response.data.kz05List[0].ake002;
	    document.all.ake002_o.value = response.data.kz05List[0].ake002;  
		document.all.aka061.value = response.data.kz05List[0].aka061;		
		document.all.eke039.value = response.data.kz05List[0].eke039;
		document.all.eke040.value = response.data.kz05List[0].eke040;
		 
		 
		var date1 = response.data.kz05List[0].aae030;
		var yy = date1.toString().substr(0,4);
		var mm= date1.toString().substr(4,2);
		var dd= date1.toString().substr(6);
		var sysdate=yy+"-"+mm+"-"+dd;
		document.all.aae030.value=sysdate;
		
		if(response.data.aae031==""){
			document.all.aae031.value="";	
		}
		else{
			var date2 = response.data.aae031;
			var yy = date2.toString().substr(0,4);
			var mm= date2.toString().substr(4,2);
			var dd= date2.toString().substr(6);
			var sysdate1=yy+"-"+mm+"-"+dd;
			document.all.aae031.value=sysdate1;
		}
				document.all.eke039.value = response.data.kz05List[0].eke039;
		document.all.eke040.value = response.data.kz05List[0].eke040;	
		 
		odin.setSelectValue("aka036",response.data.kz05List[0].aka036);
			 
		odin.setSelectValue("aka031",response.data.kz05List[0].aka031);
		odin.setSelectValue("aka032",response.data.kz05List[0].aka032);
		 
		odin.setSelectValue("aka063",response.data.kz05List[0].aka063);//医疗发票项目类别
		 
	     if(response.data.kz05List[0].aka022==1){ 
    			document.all.aka022.checked=true;//因公出差	 
			}else{
	            document.all.aka022.checked=false;
	        }
	        if(response.data.kz05List[0].ala011==1){ 
    			document.all.ala011.checked=true;//工伤
			}else{
	            document.all.ala011.checked=false;
	        }
	        
	        if(response.data.kz05List[0].ama011==1){ 
    			document.all.ama011.checked=true;//生育
			}else{
	            document.all.ama011.checked=false;
	        }
	        if(response.data.kz05List[0].aka033==1){ 
    			document.all.aka033.checked=true;//居民医疗
			}else{
	            document.all.aka033.checked=false;
	    
	        }
	 
		document.all.aka068.value = response.data.aka068;				
		document.all.aka052.value = response.data.kz05List[0].aka052;
		odin.setSelectValue("ake004",response.data.kz05List[0].ake004);			
		 
		odin.setSelectValue("aae100",response.data.kz05List[0].aae100);	
				
		document.all.aae013.value = response.data.kz05List[0].aae013;
		if(response.data.kz05List[0].aka039!=null&&response.data.kz05List[0].aka039!=""){
		//alert(response.data.ka02List[0].aka039);
		odin.setSelectValue("aka039",response.data.kz05List[0].aka039);// 中心是否显示
		}else{
		odin.setSelectValue("aka039",'0');
		}
			 
			 	if(response.data.kz05List[0].aka038!=null&&response.data.kz05List[0].aka038!=""){
		//alert(response.data.ka02List[0].aka038);
		odin.setSelectValue("aka038",response.data.kz05List[0].aka038);// 中心是否显示
		}else{
		odin.setSelectValue("aka038",'0');
		} 
	    var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.ka21List.length);
  		for(var i=0;i<response.data.ka21List.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.eae020=(response.data.ka21List[i])[0];
  			grid1Data[i].data.eka018=(response.data.ka21List[i])[1];
  			grid1Data[i].data.aka065=(response.data.ka21List[i])[2];
  			grid1Data[i].data.aka057=(response.data.ka21List[i])[3];
  			grid1Data[i].data.aka057_o=(response.data.ka21List[i])[3];
  			grid1Data[i].data.aae030=(response.data.ka21List[i])[4];
  			grid1Data[i].data.aae031=(response.data.ka21List[i])[5];
  			grid1Data[i].data.aae100=(response.data.ka21List[i])[6];
  			grid1Data[i].data.aaz235=(response.data.ka21List[i])[7];
  		 

  		}  	
  			
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  		
  		var grid2Store=Ext.getCmp("grid2").store;
  		var grid2Data=new Array(response.data.ka22List.length);
  		for(var i=0;i<response.data.ka22List.length;i++){
  			grid2Data[i]=new Ext.data.Record({});
  			grid2Data[i].data.eae020=(response.data.ka22List[i])[0];
  			grid2Data[i].data.ekz018=(response.data.ka22List[i])[1];
  			grid2Data[i].data.eke007=(response.data.ka22List[i])[2];
  			grid2Data[i].data.eke008=(response.data.ka22List[i])[3];
  			grid2Data[i].data.aae100=(response.data.ka22List[i])[4];
  			grid2Data[i].data.aaz236=(response.data.ka22List[i])[5];
  			grid2Data[i].data.aae030=(response.data.ka22List[i])[6];
  			grid2Data[i].data.aae031=(response.data.ka22List[i])[7];
  			 
  		}  		
  		grid2Store.removeAll();
  		grid2Store.add(grid2Data);
  	 	}
	
	
 
  	function click(){
  		odin.addGridRowData('grid2',{ekz018:'',eke007:'',eke008:'',aae100:1});
  		odin.addGridRowData('grid2',{ekz018:'',eke007:'',eke008:'',aae100:1});
  	}
  	function  doAddRowGrid1(e){
   var grid2Store=Ext.getCmp("grid1").store.data;
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var length = grid.store.data.length;
      if(field=='aka057'){
      if (odin.round((value-1),4)>0){
      alert("自负比例小于一");
       grid.store.getAt(row).set(field,'1');
      }
      }
          if(field=='eka018'|| field=='aka065'||field=='aae030'||field=='aae100'||field=='eae020'){

        
		    if (odin.cueSelectArrayData.length > 0) {
				eval("window." + field + "_select = odin.cueSelectArrayData; ");
		    }
 
	        if(eval("window."+field+"_select")){
 
	            sel_data  = eval(field+"_select");
	 
	            for(i=0;i<sel_data.length;i++){
	                if(sel_data[i][1] == value){
	               
	                    grid.store.getAt(row).set(field,sel_data[i][0]);
	                  
	                }
	            }
	        }
        }
        
   }
  	function doAddRow(e){
   
  		var grid2Store=Ext.getCmp("grid2").store.data;
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var eke008_grid = rowData.get('eke008'); 
        var ekz018_grid = rowData.get('ekz018');
        var eke007_grid = rowData.get('eke007');
        var aae100_grid = rowData.get('aae100');
        if(field=='eke008'){
        
        	
			var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+mm+dd;
  		odin.addGridRowData('grid2',{eae020:'',aaz236:0,ekz018:'',eke007:'',eke008:'',aae030:sysdate,aae031:'',aae100:1});	
        }
       
        if(field=='ekz018'||field=='eke007'||field=='aae100'||field=='eae020'){

        
		    if (odin.cueSelectArrayData.length > 0) {
				eval("window." + field + "_select = odin.cueSelectArrayData; ");
		    }
 
	        if(eval("window."+field+"_select")){
 
	            sel_data  = eval(field+"_select");
	 
	            for(i=0;i<sel_data.length;i++){
	                if(sel_data[i][1] == value){
	               
	                    grid.store.getAt(row).set(field,sel_data[i][0]);
	                   
	                }
	            }
	        }
        }
       
	}
</script>
 

<script type="text/javascript" src="findAcountInfoStub.js"></script>
 
<script type="text/javascript" src="TreatmentCatalogMgmt_info.js"></script>
<br>
<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>   
	 <odin:textEdit property="ake001"  onchange="ge()"  label="项目编码" required="true"/>
	    <odin:textEdit property="ake002" label="通用名" required="true" colspan="4" size="75"  onchange="getIme1()"/>
   
	
   </tr>
   <tr>
     <odin:textEdit property="eke040" label="五笔简码" readonly="true"/>
     <odin:textEdit property="eke039" label="拼音简码" readonly="true"/>	
     <odin:dateEdit property="aae030" label="开始时间" onkeydown="doTab(this)"  onblur="doAae030(this)"  required="true"/>
  
   
   
   </tr>
   
   
   <tr>
   
   
    <odin:dateEdit property="aae031" label="结束时间"  onkeydown="doTab(this)" onblur="doAae031(this)" />
      <odin:textEdit property="aka061" label="商品名"   />
    <odin:select property="aka063" codeType="AKA063" label="收费类别"   filter=" aaa102 not in(100,200,300,400)" required="true"/>
  
  
   </tr>
   <tr>  
   
 	  <odin:select property="aae100"  label="有效标志" codeType="AAE100"  value="1"  required="true"/>
	 	<odin:select property="aka036" codeType="AKA036" label="限制使用标志"  value="0"  />
	    <odin:select property="aka031" codeType="AKA031" label="进口类标志" value="0"   />
	
   </tr>
    <tr>
     	    <odin:select property="aka032" codeType="AKA032" label="限制类标志" value="0"  />
    
      	 <odin:textEdit property="aka052" label="单位"  />    
   <odin:textEdit property="aka068" label="参考价格" />
  	 </tr>
   <tr> 
   	
 	 <odin:select property="ake004" label="产地属性" value="0"  codeType="AKE004"/>	
	  <odin:textEdit property="aae013" label="备注说明" value="" size="75" colspan="4"/> 
   
   </tr>
   <tr>  
    
       <td align="right"><font size="2">使用标志</font></td>  
   <td  >
           <table>
           <tr>
                  <td>   <odin:checkbox property="aka022"  label="医疗" /> </td>
                  <td>     <odin:checkbox property="ala011" label="工伤" /> </td>
                   <td>    <odin:checkbox property="ama011"  label="生育" /> </td>
                    <td>    <odin:checkbox property="aka033"  label="居民医疗" /> </td>
         </tr>
           </table>
                <odin:select property="aka038"  label="中心是否显示" codeType="AKA038"   value="1"  required="true"/> 
               <odin:select property="aka039"  label="目录范围" codeType="AKA039"   value="0"   size="12"  required="true"/> 
  
  </td>
      <odin:hidden property="aaz231"/>	
          <odin:hidden property="aka022Flag"/>
     <odin:hidden property="ala011Flag"/>
     <odin:hidden property="ama011Flag"/>
     <odin:hidden property="aka033Flag"/>	   
      
     <odin:hidden property="biaoji"/>	
       <odin:hidden property="ake001_o"/>	
       <odin:hidden property="ake002_o"/>	
   

   <tr>
     <td></td>
     <td colspan="5" align="right">
     	<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>  
     	<odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
     	<odin:gridSelectColJs name="eka018" codeType="EKA018"></odin:gridSelectColJs>
     	<odin:gridSelectColJs name="aka065"  codeType="AKA065" ></odin:gridSelectColJs>
     	<odin:editgrid property="grid1" autoFill="false" width="600" height="220" afteredit="doAddRowGrid1" title="自负比例信息">
		<odin:gridJsonDataModel>
	     <odin:gridDataCol name="aaz235" />
		  <odin:gridDataCol name="ake001" />
		 
		  <odin:gridDataCol name="eka018" />
		  <odin:gridDataCol name="aka065" />   
		  <odin:gridDataCol name="aka057" />  
		  <odin:gridDataCol name="aae030" />
		  <odin:gridDataCol name="aae031"  />     
		    <odin:gridDataCol name="aae100" isLast="true"/>                                               
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>     

		  <odin:gridColumn  header="自负比例序列号" hidden="true"  dataIndex="aaz235" width="80"/>	
		  <odin:gridColumn  header="药品编码" dataIndex="ake001" width="80" hidden="true"/>	
		  
		  <odin:gridColumn  header="自负人群分类" dataIndex="eka018" codeType="EKA018"  edited="false" editor="select" width="80"/>	
		  <odin:gridColumn  header="收费等级" dataIndex="aka065"  codeType="AKA065" editor="select"  width="120"/>		
	      <odin:gridColumn  header="修改前的自负比例" dataIndex="aka057_o"  hidden="true" editor="number"  width="80"/>
		  <odin:gridColumn  header="自负比例" dataIndex="aka057"  editor="number"  width="80"/>
		  <odin:gridColumn  header="开始时间" dataIndex="aae030" editor="number" width="80" />
		  <odin:gridColumn  header="结束时间" dataIndex="aae031" editor="number" width="80"  />
		   <odin:gridColumn  header="有效标志" dataIndex="aae100" hidden="true" editor="select" codeType="aae100" width="80" isLast="true"/>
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
   	 <td></td>
     <td colspan="5" align="center">
     	<odin:gridSelectColJs name="ekz018" codeType="EKZ018"></odin:gridSelectColJs>
     	<odin:gridSelectColJs name="eke007" codeType="EKE007"></odin:gridSelectColJs>
 	
     	<odin:editgrid property="grid2" afteredit="doAddRow" autoFill="false" width="600" height="150" title="支付限制信息">
		<odin:gridJsonDataModel>
		  <odin:gridDataCol name="aaz236" />
		  
		  
		  <odin:gridDataCol name="ekz018" />
		  <odin:gridDataCol name="eke007" /> 
		  <odin:gridDataCol name="eke008"/> 

		  <odin:gridDataCol name="aae030" />
		  <odin:gridDataCol name="aae031" /> 
		  <odin:gridDataCol name="aae100" isLast="true"/>                                          
	 	</odin:gridJsonDataModel>
		<odin:gridColumnModel> 
		  <odin:gridColumn  header="限制类序列号" hidden="true" dataIndex="aaz236" width="80" />   
		 
		 
		  <odin:gridColumn  header="限制人群分类" dataIndex="ekz018" codeType="EKZ018" editor="select" width="110"/>
		  <odin:gridColumn  header="限制分类" dataIndex="eke007" codeType="EKE007" editor="select" width="100"/>
		  <odin:gridColumn  header="限制数量/金额" dataIndex="eke008" selectOnFocus="true" editor="number" width="80" />
		  
          
		  <odin:gridColumn  header="开始时间" editor="number" minLength="8" maxLength="8" selectOnFocus="true" dataIndex="aae030" width="80" />
		  <odin:gridColumn  header="结束时间" editor="number" maxLength="8" minLength="8" selectOnFocus="true" dataIndex="aae031" width="80" />
		  <odin:gridColumn  header="有效标志" dataIndex="aae100" hidden="true" codeType="AAE100" editor="select" width="60" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			 	{
			        data:[]
			    }				
		</odin:gridJsonData>
		</odin:editgrid>
     </td>
	
  </tr>
</table>





 
<script>   
Ext.onReady(function(){
	doInitWin();
});
</script>
 
</odin:base>
</body>
</html>

