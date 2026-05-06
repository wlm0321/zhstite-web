function getIme1()
    {	
    	var ake002;
    	ake002=document.all.ake002.value;
    	if(ake002!=""){ 
			getIme(ake002,getImeSuccess,null);
		}
    }
    
    function getImeSuccess(response){
        document.all.eke039.value=response.data.aka020;
        document.all.eke040.value=response.data.aka021;		
	}
	
function toNewAdd(){//  新增情况
odin.setDateReadOnly("aae031",true);
document.all.aae031.readOnly=true;
             var date=SysParam.sysdate 	;
             //date.setDate(date.getDate()+1);
			var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
			var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
			var sysdate=date.getFullYear()+mm+dd;	
    			document.all.aka022.checked=false;//因公出差	 
    			document.all.ala011.checked=true;//工伤    
    			document.all.ama011.checked=false;//生育		 
    			document.all.aka033.checked=false;//居民医疗
    			document.all('aka022').disabled=true;
  	      		document.all('ala011').disabled = false; 
  	      		document.all('ama011').disabled = true; 
  	     		document.all('aka033').disabled = true; 
		//odin.addGridRowData('grid1',{aaz235:'', eka018:10,aka065:7,aka057:'1',aae030:sysdate,aae031:'' ,aae100:1});		//自负比例
	  //  odin.addGridRowData('grid1',{aaz235:'', eka018:30,aka065:7,aka057:'1',aae030:sysdate,aae031:'' ,aae100:1});	
	   // odin.addGridRowData('grid1',{aaz235:'', eka018:40,aka065:7,aka057:'1',aae030:sysdate,aae031:'' ,aae100:1});	
	    odin.addGridRowData('grid1',{aaz235:'', eka018:60,aka065:7,aka057:'1',aae030:sysdate,aae031:'' ,aae100:1});	
	   // odin.addGridRowData('grid1',{aaz235:'', eka018:70,aka065:7,aka057:'1',aae030:sysdate,aae031:'' ,aae100:1});	
		odin.addGridRowData('grid2',{eae020:'',aaz236:0,ekz018:'',eke007:'',eke008:'',aae030:sysdate,aae031:'',aae100:''});
}
function succ(response){
document.all.ake001.value=response.data;
	}
	function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}
function doAae030(obj){
	doTime(obj);
	/*if(document.all.biaoji.value=='0'){
	var thisTime = obj.value.replace(/-/g,"");
        var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+mm+dd;	
	if(thisTime<sysdate){
		alert("开始时间不能小于今天");
		obj.value="";
		return;
	}
	}*/
} 

function doAae031(obj){
	doTime(obj);
	if(document.all.biaoji.value=='-1'){//停止
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime<document.all.aae030.value.replace(/-/g,"")){
		alert("结束时间不能早于今天");
		obj.value="";
		return;
	}
	}
	
}    

 	function save1(){
			var medDTO={}
		 medDTO.biaoji=document.all.biaoji.value;
		 medDTO.ake001=document.all.ake001.value;
		 medDTO.ake001_o=document.all.ake001_o.value;
		  medDTO.ake002=document.all.ake002.value;
		  medDTO.ake002_o=document.all.ake002_o.value;
		 getRepeat(medDTO ,success,null);
		     
	 
	}
	function success(response){
	 
	 var errmsg=response.data.errmsg;
	var flag=response.data.flag;
	 
	if(flag=='-1'){
		alert("该"+errmsg+"已存在请修改");
	}else{
		   odin.getGridJsonData("grid2");	
			odin.getGridJsonData("grid1");	
			 
			if(document.all.aka022.checked==true){
			 document.all.aka022Flag.value="1";
			}else{
		    	document.all.aka022Flag.value="0";
		   
			}
			if(document.all.ala011.checked==true){
			  document.all.ala011Flag.value="1";
			}else{
		    	 document.all.ala011Flag.value="0";
			}
			if(document.all.ama011.checked==true){
			  document.all.ama011Flag.value="1";
			 
			}else{
		    	 document.all.ama011Flag.value="0";
			}
			 
			if(document.all.aka033.checked==true){
			  document.all.aka033Flag.value="1";
			  
			}else{
		    	document.all.aka033Flag.value="0";
		     
			}
			 
			odin.submit(document.InjuryCatalogForm,doSuccess,null);
	} 
	 
}

function doSuccess(){
	  window.returnValue="1"; //查询
	if(document.all.biaoji.value=='0'){//新增 
	   alert("保存成功");
	  
	    odin.formClear(document.InjuryCatalogForm);
  		odin.ext.getCmp('grid2').store.removeAll();
  		odin.ext.getCmp('grid1').store.removeAll();
  	    document.all.biaoji.value='0';
  		toNewAdd();
 
  	odin.setSelectValue("aka036",'0');
  	odin.setSelectValue("aka031",'0');
  	odin.setSelectValue("aka032",'0');
  	odin.setSelectValue("ake004",'0');
   
  	odin.setSelectValue("aae100",'1');
	}else{
    	alert("保存成功");
    	 
	}
	}
function doInitWin(){
	 	if(obj.biaoji==1||obj.biaoji==-1){ // 修改   停止
	 	if(obj.biaoji==1){// 修改
	 		odin.setDateReadOnly("aae030",true);
  			document.all.aae030.readOnly=true;
  			odin.setDateReadOnly("aae031",true);
  		    document.all.aae031.readOnly=true;
  		     document.all.biaoji.value='1';
	 	}else{
	 	odin.setDateReadOnly("aae030",true);
	 	document.all.aae030.readOnly=true;
  		document.all.ake001.readOnly=true;
  		document.all.ake002.readOnly=true; 
  		document.all.aka061.readOnly=true;
        document.all('aka063_combo').readOnly = true;
		   	odin. setComboReadOnly ('aka063',true);
		   	   document.all('aae100_combo').readOnly = true;	
			odin. setComboReadOnly ('aae100',true); 	
		   document.all('aka036_combo').readOnly = true;	    
			odin. setComboReadOnly ('aka036',true);	
		   	document.all('aka031_combo').readOnly = true;		    
			odin. setComboReadOnly ('aka031',true);
		    document.all('aka032_combo').readOnly = true;	
			odin. setComboReadOnly ('aka032',true);
		  document.all.aka068.readOnly=true;
		  document.all.aka052.readOnly=true;
		  document.all.ake004.readOnly=true;
		  document.all.aae013.readOnly=true;
		  
  	      document.all('aka022').disabled=true;
  	      document.all('ala011').disabled = false; 
  	      document.all('ama011').disabled = true; 
  	      document.all('aka033').disabled = true; 
  	      document.all('ake004_combo').readOnly = true;
        	odin. setComboReadOnly ('ake004',true);
     	
  		 document.all.biaoji.value='-1'; 	//停止	
	 	}  
			var ake001=obj.ake001;		
			if(ake001!=""){
			// 
			findAcountInfo(ake001,queryMedInfoSuccess,null);
			}
		}else{
		 document.all.biaoji.value='0';
			toNewAdd();
	}
	}		


	
function ge(){
	 if(document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "").length<3){
	 var medDTO={};
	   medDTO.ake001=document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "")
	 	getAke001(medDTO,succ,null);
	 }
}	
function succ(response){
	document.all.ake001.value=response.data;
}
  		
function eab032Change(){
	var eab032=document.all.eab032.value;
	var sel_data  = eval("eab032_select");
            for(var m=0;m<sel_data.length;m++){
	        	if(sel_data[m][0] == eab032){
	            	var values = sel_data[m][1];
	            	document.all.ake002.value=document.all.ake002.value+'('+values+')';
	                break;
	          	}
           	}   
}

