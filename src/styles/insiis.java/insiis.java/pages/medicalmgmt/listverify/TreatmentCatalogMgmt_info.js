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
            var date=new Date();
			var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
			var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
			var sysdate=date.getFullYear()+mm+dd;	
			 
			
	 
    			document.all.aka022.checked=true;//因公出差	 
    			document.all.ala011.checked=true;//工伤    
    			document.all.ama011.checked=true;//生育		 
    			document.all.aka033.checked=true;//居民医疗
		 
		odin.addGridRowData('grid1',{aaz235:'', eka018:10,aka065:7,aka057:'1',aae030:sysdate,aae031:'' ,aae100:1});		//自负比例
	    odin.addGridRowData('grid1',{aaz235:'', eka018:30,aka065:7,aka057:'1',aae030:sysdate,aae031:'' ,aae100:1});	
	    odin.addGridRowData('grid1',{aaz235:'', eka018:40,aka065:7,aka057:'1',aae030:sysdate,aae031:'' ,aae100:1});	
	    odin.addGridRowData('grid1',{aaz235:'', eka018:60,aka065:7,aka057:'1',aae030:sysdate,aae031:'' ,aae100:1});	
	    odin.addGridRowData('grid1',{aaz235:'', eka018:70,aka065:7,aka057:'1',aae030:sysdate,aae031:'' ,aae100:1});	
		
		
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

function doAae031(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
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
			 
			 
			odin.submit(document.TreatmentCatalogForm,doSuccess,null);
	} 
	 
}

function doSuccess(){
	if(document.all.biaoji.value!='1'){//新增 
	   alert("保存成功");
	 
	   odin.formClear(document.TreatmentCatalogForm);
  		odin.ext.getCmp('grid2').store.removeAll();
  		odin.ext.getCmp('grid1').store.removeAll();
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
  		


