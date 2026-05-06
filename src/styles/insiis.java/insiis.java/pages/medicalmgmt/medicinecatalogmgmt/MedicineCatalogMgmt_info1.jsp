<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>药品目录维护</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
</head>
<body>
<odin:base>
<script>
	var obj = window.dialogArguments;
	function getIme2(){	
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
	 function checkAke001(){
	 	if(document.all.ake001.value.length>11||document.all.ake001.value.length<11){
	 		alert("项目编码的长度必须为11位");  
	 		document.all.ake001.value="";
	 		return;  
	 	} 
	 }
	function queryMedInfoSuccess(response){
		document.all.aaz231.value = response.data.ka02List[0].aaz231;		
		document.all.ake001.value = response.data.ka02List[0].ake001;//社保编码
		document.all.ake001_o.value=response.data.ka02List[0].ake001; //用于判断重复
	    document.all.ake002.value = response.data.ka02List[0].ake002;//社保通用名称
		document.all.ake002_o.value = response.data.ka02List[0].ake002; 
		document.all.aka062.value = response.data.ka02List[0].aka062;	//英文名
		 
		document.all.aka061.value = response.data.ka02List[0].aka061;	//商品名	
		document.all.eke039.value = response.data.ka02List[0].eke039;   //拼音简码
		document.all.eke040.value = response.data.ka02List[0].eke040;   //五笔简码
		document.all.eke013.value = response.data.ka02List[0].eke013;   //省统一编码
	 	document.all.aka040.value = response.data.ka02List[0].aka040;   
		document.all.aka041.value = response.data.ka02List[0].aka041;   
		document.all.aka042.value = response.data.ka02List[0].aka042;   
		document.all.aka043.value = response.data.ka02List[0].aka043;	  
		document.all.aka044.value = response.data.ka02List[0].aka044;
		document.all.gam001.value = response.data.ka02List[0].gam001; 
		  
		if (response.data.ka02List[0].aka045!='') {
		   odin.setSelectValue("aka045",response.data.ka02List[0].aka045); 
		}
		if (response.data.ka02List[0].aka046!='') {
		   odin.setSelectValue("aka046",response.data.ka02List[0].aka046); 
		}
		if (response.data.ka02List[0].aka047!='') {
		   odin.setSelectValue("aka047",response.data.ka02List[0].aka047); 
		}
  
		var date1 = response.data.ka02List[0].aae030;
		var yy = date1.toString().substr(0,4);
		var mm= date1.toString().substr(4,2);
		var dd= date1.toString().substr(6);
		var sysdate=yy+"-"+mm+"-"+dd;
		document.all.aae030.value=sysdate;   
		if(response.data.aae031==""){
			document.all.aae031.value="";	
			if(document.all.biaoji.value=='-1'){//如果是停止 就打上现在时间
				sysdate=SysParam.sysdate.format('Y-m-d')	;
				document.all.aae031.value=sysdate;	
			}
		}else{
			document.all.s1.disabled=true;
			if(document.all.biaoji.value=='-1'){
				odin.setDateReadOnly("aae031",true);
	 			document.all.aae031.readOnly=true;
			}
			var date2 = response.data.aae031;
			var yy = date2.toString().substr(0,4);
			var mm = date2.toString().substr(4,2);
			var dd = date2.toString().substr(6);
			var sysdate1 = yy+"-"+mm+"-"+dd;
			document.all.aae031.value=sysdate1;
		}
		 
		document.all.ake002.value = response.data.ka02List[0].ake002;
		
		  
		odin.setSelectValue("aka064",response.data.ka02List[0].aka064);//处方标志		
		odin.setSelectValue("aka063",response.data.ka02List[0].aka063);//收费类别	 
		odin.setSelectValue("aka036",response.data.ka02List[0].aka036);//限制范围	 
		odin.setSelectValue("aka031",response.data.ka02List[0].aka031);// 进口类标志		 
		odin.setSelectValue("aka032",response.data.ka02List[0].aka032);	//	限制类标志	
		
		if(response.data.ka02List[0].aka034!=null&&response.data.ka02List[0].aka034!=""){
			odin.setSelectValue("aka034",response.data.ka02List[0].aka034);// 复方标志
		}else{
		odin.setSelectValue("aka034","0");// 不复方
		}
		if(response.data.ka02List[0].aka038!=null&&response.data.ka02List[0].aka038!=""){
		//alert(response.data.ka02List[0].aka038);
			odin.setSelectValue("aka038",response.data.ka02List[0].aka038);// 中心是否显示
		}
		//alert(response.data.ka02List[0].aka039);
		if(response.data.ka02List[0].aka039!=null&&response.data.ka02List[0].aka039!=""){
		//alert(response.data.ka02List[0].aka038);
		odin.setSelectValue("aka039",response.data.ka02List[0].aka039);// 中心是否显示
		}else{
		odin.setSelectValue("aka039",'0');
		}
		
		
		document.all.aka068.value = response.data.aka068;	//价格				 
		document.all.eke047.value = response.data.ka02List[0].eke047;
		document.all.aka052.value = response.data.ka02List[0].aka052;	
		document.all.aka070.value = response.data.ka02List[0].aka070;//剂型		  
		document.all.aka074.value = response.data.ka02List[0].aka074;//规格
		document.all.eke003.value = response.data.ka02List[0].eke003;			 
		document.all.eke004.value = response.data.eke004;
	    document.all.eke001.value = response.data.ka02List[0].eke001;
		odin.setSelectValue("ake004",response.data.ka02List[0].ake004);		
		document.all.eke005.value = response.data.ka02List[0].eke005;
		odin.setSelectValue("aae100",response.data.ka02List[0].aae100);	 
	     if(response.data.ka02List[0].aka022==1){
    			document.all.aka022.checked=true;//因公出差	 
			}else{
	            document.all.aka022.checked=false;
	        }
	        if(response.data.ka02List[0].ala011==1){ 
    			document.all.ala011.checked=true;//工伤
			}else{
	            document.all.ala011.checked=false;
	        }
	        if(response.data.ka02List[0].ama011==1){ 
    			document.all.ama011.checked=true;//生育
			}else{ 	
	            document.all.ama011.checked=false;
	        }
	        if(response.data.ka02List[0].aka033==1){ 
    			document.all.aka033.checked=true;//居民医疗
			}else{
	            document.all.aka033.checked=false;
	        }
	        if(response.data.ka02List[0].aka035==1){ 
    			document.all.aka035.checked=true;//居民医疗儿童
			}else{
	            document.all.aka035.checked=false;
	        }
	          
		document.all.aka022.value = response.data.ka02List[0].aka022;
		 
		 
		
		document.all.aae013.value = response.data.ka02List[0].aae013;
		  
	    var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.ka21List.length);
  		for(var i=0;i<response.data.ka21List.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.eae020=(response.data.ka21List[i])[0];
  			grid1Data[i].data.eka018=(response.data.ka21List[i])[1];
  			grid1Data[i].data.aka065=(response.data.ka21List[i])[2];
  		    grid1Data[i].data.aka065_o=(response.data.ka21List[i])[2];
  		
  			grid1Data[i].data.aka057=(response.data.ka21List[i])[3];
  			grid1Data[i].data.aka057_o=(response.data.ka21List[i])[3];
  			grid1Data[i].data.aae030=(response.data.ka21List[i])[4];
  			grid1Data[i].data.aae031=(response.data.ka21List[i])[5];
  			 
  			 if(grid1Data[i].data.aae031==null){
  			 
  			 
  			 }
  			  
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
  		//将  系统时间 往前 推 一天
  		var date=SysParam.sysdate	;
		date.setDate(date.getDate()+1);

		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+""+mm+""+dd;	
  		odin.addGridRowData('grid2',{eae020:'',aaz236:0,ekz018:'',eke007:'',eke008:'',aae030:sysdate,aae031:'',aae100:1});
  		
  		var grid3Store=Ext.getCmp("grid3").store;
  		var grid3Data=new Array(response.data.kz12List.length);
  		for(var i=0;i<response.data.kz12List.length;i++){
  			grid3Data[i]=new Ext.data.Record({});
  			grid3Data[i].data.aaz238=(response.data.kz12List[i])[0];
  			grid3Data[i].data.aka068=(response.data.kz12List[i])[1];
  			grid3Data[i].data.aae030=(response.data.kz12List[i])[2];
  			grid3Data[i].data.aae031=(response.data.kz12List[i])[3];
  			grid3Data[i].data.aae100=(response.data.kz12List[i])[4];
  		}  		 
  		grid3Store.removeAll();
  		grid3Store.add(grid3Data);	
  		
  		odin.addGridRowData('grid3',{aaz238:0,aka068:0,aae030:sysdate,aae031:'',aae100:1});
  		
  	}
  	
  	function doChange(e){
		var grid = e.grid;
    	var value = e.value;
    	var row = e.row;
    	var column = e.column;
    	var rowData = grid.store.getAt(row);
     	if(document.all.biaoji.value=='-1'){
     		e.cancel = true;
     		return;
   		}
   		if((rowData.get('aae031')!=null&& rowData.get('aae031')!="")){
     		e.cancel = true;
   		}else{
   			e.cancel =false;
   		}
	}
  	function doChange1(e){
	
	var grid = e.grid;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var rowData = grid.store.getAt(row);
     if(document.all.biaoji.value=='-1'){
    
     e.cancel = true;
     return;
   }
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
        
      
     
     
         
		var sysdate=SysParam.sysdate.format('Ymd');	
	    	//----------------------------
   	 
	if(field=='aka065'){
		 
	       	var params = {};
	  	params.querySQL = " select * from v_aa10 where aaa100='AKA065' and aaa103 = '"+value.replace(/(^\s*)|(\s*$)/g, "")+"'";
	    params.sqlType = "SQL";
	    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	    var data = odin.ext.decode(req.responseText).data.data;   
	    
    	if(data!=null&&data.length>0){
    		selectData = new Array(data.length);
    		 grid.store.getAt(row).set('aka057',data[0].aaa105);
    	 if((data[0].aaa102=='8')&&(grid.store.getAt(row).get('eka018')=='30')){
    	 
    	 grid.store.getAt(row).set('aka057',0);
    	 }
    	 grid.store.getAt(row).set('aae030',sysdate);	 	 
    	} 
	}		
	 //----------------------------
      if(field=='aka057'){
      if (odin.round((value-1),4)>0||odin.round((value-(-1)),4)<1){
      alert("自负比例最大一,最小零");
       grid.store.getAt(row).set(field,'1');
     
       return;
      }
       grid.store.getAt(row).set('aae030',sysdate);
      }
      /////////////////////////////
      
         if(field=='aae030'){  
       var thisTime =value;  
	if(thisTime<sysdate){
      alert("修改时，生效时间最早为明天");
      
       grid.store.getAt(row).set(field,sysdate);
      }
      }
      //////////////////////////////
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
       /////////////////////////////
          var date=SysParam.sysdate;
      
        
		var sysdate=SysParam.sysdate.format('Ymd');
		 
         if(field=='aae030'){  
       var thisTime =value;  
	if(thisTime<sysdate){
      alert("修改时，生效时间最早为明天");
      
       grid.store.getAt(row).set(field,sysdate);
      }
      }
      //////////////////////////////
        if(field=='eke008'){
        
            var length = grid.store.data.length;   
        if((row+1) == length){ 	
		 
  		odin.addGridRowData('grid2',{eae020:'',aaz236:0,ekz018:'',eke007:'',eke008:'',aae030:sysdate,aae031:'',aae100:1});	
        }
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
	function doAddRowGrid2(e){
   
  		var grid2Store=Ext.getCmp("grid3").store.data;
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
       /////////////////////////////
          var date=SysParam.sysdate;
      
        
		var sysdate=SysParam.sysdate.format('Ymd');
		 
         if(field=='aae030'){  
       var thisTime =value;  
	if(thisTime<sysdate){
      alert("修改时，生效时间最早为明天");
      
       grid.store.getAt(row).set(field,sysdate);
      }
      }
      //////////////////////////////
        if(field=='aka068'){
        
            var length = grid.store.data.length;   
        if((row+1) == length){ 	
		 odin.addGridRowData('grid3',{aaz238:0,aka068:0,aae030:sysdate,aae031:'',aae100:1});
        }
       }
       
	}
</script>
<script type="text/javascript" src="getTyImeStub.js"></script>
<script type="text/javascript" src="findAcountInfoStub.js"></script>
<script type="text/javascript" src="getImeStub.js"></script>
<script type="text/javascript" src="MedicineCatalogMgmt_info.js"></script>
<script type="text/javascript" src="getRepeatStub.js"></script>


<script type="text/javascript" src="getAke001Stub.js"></script>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medicinecatalogmgmt/SaveAction.do?method=save" method="post">
<br>
<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
	<tr>   
		<odin:textEdit property="ake001" label="省统一编码" required="true" />
		<odin:textEdit property="ake002" label="中心名称" onchange="getIme1()" size="79" colspan="4" required="true"/>	
   </tr>
   <tr>
		<odin:textEdit property="eke013" label="13位编码" />	
      	<odin:textEdit property="eke039" label="拼音简码" readonly="false"/>	
   	 	<odin:textEdit property="eke040" label="五笔简码" readonly="true" />
   </tr>
   <tr> 
        <odin:textEdit property="aka070" label="中心剂型" />
        <odin:textEdit property="eke047" label="限制标记" />
    	<odin:textEdit property="eke004" label="目录批次" />
   </tr>
   <tr> 
       	<odin:textEdit property="aka062" label="英文名" />
      	<odin:dateEdit property="aae030" label="生效时间" onkeydown="doTab(this)" onblur="doAae030(this)" required="true"/>
    	<odin:dateEdit property="aae031" label="失效时间" onkeydown="doTab(this)" onblur="doAae031(this)" />
   </tr>
   <tr>   
		<odin:select property="aka063" codeType="AKA063" label="收费类别" filter=" aaa102  in(100,200,300)"  required="true"/>
     	<odin:textEdit property="aka043" label="招标通用名" value="" size="80" colspan="4"/>
    </tr>
    <tr>	
       	<odin:textEdit property="aka040" label="招标剂型" value="" />
       	<odin:textEdit property="aka074" label="招标规格" value="" size="80" colspan="4"/>
	</tr>
    <tr>
      	<odin:textEdit property="aka041" label="转换比"   />
      	<odin:textEdit property="aka042" label="包装材质"   />
		<odin:textEdit property="aka052" label="单位"  />  
	</tr>
   <tr> 
      	<odin:textEdit property="aka061" label="招标商品名" value=""  />
     	<odin:textEdit property="eke001" label="生产厂家" value="" size="80" colspan="4"/>
	</tr>
	<tr>    
		<odin:textEdit property="aka068" label="参考价格"   />
    	<odin:textEdit property="aka044" label="招标编码" value="" size="80" colspan="4"/>
	</tr>
	<tr>  
   		<odin:textEdit property="aka045" label="医保分类"   />
 		<odin:select property="aka064" codeType="AKA064"  value='0'    label="处方标志" />
		<odin:select property="aka036" label="限制范围" value='0'  codeType="aka036" />	
	</tr>
  	<tr> 
   	 	<odin:select property="aka031" codeType="AKA031" label="进口类标志" value='0' />
   		<odin:select property="aka032" codeType="AKA032" value='0'  label="审批标记" />
		<odin:textEdit property="eke005" label="批准文号" />	
   	</tr>
  	<tr>	
   		<odin:textEdit property="eke003" label="用法" />
	 	<odin:select property="ake004" label="产地属性" value='0' codeType="AKE004"/>	
   		<odin:select property="aae100"  label="有效标志" codeType="AAE100" value='1'  required="true"/> 
  	</tr>
   	<tr>
		<odin:select property="aka039"  label="目录范围" codeType="AKA039" size="24"  required="true"/> 
   		<odin:select property="aka047" codeType="aka047" label="目录属性" />
    	<odin:select property="aka046" codeType="AKA046" label="监控标记" filter="aaa105 in('0','1')" />
 	</tr>
 	<tr>
		<odin:textEdit property="aka059" label="业务操作备注"  colspan="8" size="137"/> 
	</tr>
   		<odin:textarea  property="aae013" label="限制内容" value="" rows="4" colspan="8"/>
   	<tr> 
   	<tr>
	   <odin:textEdit property="gam001" label="药品国家编码"  colspan="8" size="40"/> 
	</tr> 
		<td align="right" ><font size="2">使用标志</font></td>  
		<td>
			<table>
	           <tr>
                  <td> <odin:checkbox property="aka022"  label="职工医保" /> </td>
                  <td> <odin:checkbox property="ala011" label="工伤" /> </td>
                  <td> <odin:checkbox property="ama011"  label="生育" /> </td>
	         	</tr>
			</table>
		</td>
		<td colspan="4">
		  	<table>
	           <tr> 
					<td>
						<table>
				           <tr>
			                  <td> <odin:checkbox property="aka033"  label="居民医保"/> </td>
                  			  <td> <odin:checkbox property="aka035" label="居民医保儿童"/> </td>
				         	</tr>
						</table>
					</td>
		      	<odin:select property="aka038" label="中心是否显示" codeType="AKA038" value="1" size="7" required="true"/> 
		        <odin:select property="aka034" label="复方是否支付" codeType="AKA034" value="0" size="7" required="true"/> 
		        </tr>
		   	</table>  
	    </td>
	</tr>
   	<tr>  
		<odin:hidden property="aaz231"/>
     	<odin:hidden property="aka022Flag"/>
     	<odin:hidden property="ala011Flag"/>
     	<odin:hidden property="ama011Flag"/>
     	<odin:hidden property="aka033Flag"/>
     	<odin:hidden property="aka035Flag"/>		
       	<odin:hidden property="ake001_o"/>	
       	<odin:hidden property="ake002_o"/>	
     	<odin:hidden property="biaoji"/> 
	</tr>
    <tr>
		<td></td>
		<td colspan="5" align="right">
			<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>  
	     	<odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
	     	<odin:gridSelectColJs name="eka018" codeType="EKA018"></odin:gridSelectColJs>
	     	<odin:gridSelectColJs name="aka065"  codeType="AKA065" ></odin:gridSelectColJs>
	     <odin:editgrid property="grid1" autoFill="false" width="705" height="170" beforeedit="doChange"  afteredit="doAddRowGrid1" title="自负比例信息">
			<odin:gridJsonDataModel>
		     	<odin:gridDataCol name="aaz235" />
			  	<odin:gridDataCol name="ake001" />
			  	<odin:gridDataCol name="eka018" />
			  	<odin:gridDataCol name="aka065" />   
				<odin:gridDataCol name="aka065_o" /> 
			  	<odin:gridDataCol name="aka057" />  
			  	<odin:gridDataCol name="aae030" />
			  	<odin:gridDataCol name="aae031"  />     
			    <odin:gridDataCol name="aae100" isLast="true"/>                                               
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
		  		<odin:gridColumn  header="自负比例序列号" hidden="true"  dataIndex="aaz235" width="80"/>	
		  		<odin:gridColumn  header="药品编码" dataIndex="ake001" width="80" hidden="true"/>	
		  		<odin:gridColumn  header="自负人群分类" dataIndex="eka018" codeType="EKA018" edited="false" editor="select" width="80"/>	
		  		<odin:gridColumn  header="自付分类" dataIndex="aka065"  codeType="AKA065" editor="select"  width="120"/>		
	      		<odin:gridColumn  header="修改前的自付分类" dataIndex="aka065_o"  editor="number" hidden="true" width="120"/>
	      		<odin:gridColumn  header="修改前的自负比例" dataIndex="aka057_o"  hidden="true" editor="number"  width="80"/>
		  		<odin:gridColumn  header="自负比例" dataIndex="aka057"  editor="number" edited="false"  width="80"/>
		  		<odin:gridColumn  header="生效时间" dataIndex="aae030" editor="number"  minLength="8" maxLength="8" minLength="8" width="80" />
		  		<odin:gridColumn  header="失效时间" dataIndex="aae031"  edited="false"  minLength="8" maxLength="8" editor="number" width="80"  />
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
 	
     	<odin:editgrid property="grid2" afteredit="doAddRow"  beforeedit="doChange1"  autoFill="false" width="705" height="150" title="支付限制信息">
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
		  <odin:gridColumn  header="限制数量/金额" dataIndex="eke008" selectOnFocus="true" editor="number" width="120" />
		  
          
		  <odin:gridColumn  header="生效时间" editor="number" minLength="8" maxLength="8" selectOnFocus="true" dataIndex="aae030" width="80" />
		  <odin:gridColumn  header="失效时间" editor="number" maxLength="8" minLength="8" selectOnFocus="true" dataIndex="aae031" width="80" />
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
  
  <tr>  
   	 <td></td>
     <td colspan="5" align="center">
     	<odin:gridSelectColJs name="ekz018" codeType="EKZ018"></odin:gridSelectColJs>
     	<odin:gridSelectColJs name="eke007" codeType="EKE007"></odin:gridSelectColJs>
 	
     	<odin:editgrid property="grid3" autoFill="false" width="705" height="150" title="参考价格信息"
     	afteredit="doAddRowGrid2"   >
		<odin:gridJsonDataModel>
		  <odin:gridDataCol name="aaz238" />
		  
		  
		  <odin:gridDataCol name="aka068" /> 

		  <odin:gridDataCol name="aae030" />
		  <odin:gridDataCol name="aae031" /> 
		  <odin:gridDataCol name="aae100" isLast="true"/>                                          
	 	</odin:gridJsonDataModel>
		<odin:gridColumnModel> 
		  <odin:gridColumn  header="限制类序列号" hidden="true" dataIndex="aaz236" width="80" />   
		 
		  <odin:gridColumn  header="限制数量/金额" dataIndex="aka068" selectOnFocus="true" editor="number" width="120" />
		  
          
		  <odin:gridColumn  header="生效时间" editor="number" minLength="8" maxLength="8" selectOnFocus="true" dataIndex="aae030" width="80" />
		  <odin:gridColumn  header="失效时间" editor="number" maxLength="8" minLength="8" selectOnFocus="true" dataIndex="aae031" width="80" />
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

 



<br>
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="保存" handler ="save1"  property="s1"/></td>
   </tr>
</table> 
</odin:form> 
<script>   
Ext.onReady(function(){
	doInitWin(); 
});
</script>
 
</odin:base>
</body>
</html>
<tags:SysParam/>

