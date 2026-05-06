function getApplyInfo1(){
		odin.ext.getCmp('kc24List').store.removeAll();
		var ake010_str=document.all.ake010_str.value;
		var ake010_end=document.all.ake010_end.value;
		var akc190=document.all.akc190.value;
		var aaz107=document.all.akb020.value;
		var aac001=document.all.aac001.value;
		var eac001=document.all.eac001.value;
		var aaz216=document.all.aaz216.value;
		var reDTO={};
		reDTO.ake010_str=document.all.ake010_str.value;
		reDTO.ake010_end=document.all.ake010_end.value;
		reDTO.akc190=document.all.akc190.value;
		reDTO.aaz107=document.all.akb020.value;
		reDTO.aac001=document.all.aac001.value;
		reDTO.eac001=document.all.eac001.value;
		reDTO.aaz216=document.all.aaz216.value;
		reDTO.aac003=document.all.aac003.value;
		reDTO.aae135=document.all.aae135.value;
		if (document.all.radio[0].checked){
			reDTO.flag = 0;
		}
		if (document.all.radio[1].checked){
			reDTO.flag = 1;
		}
		if (document.all.radio[2].checked){
			reDTO.flag = 2;
		}
  		getApplyInfo(reDTO,getApplyInfoSuccess,null);		
  	}
  	
  	function getApplyInfoSuccess(response){
  		var kc24ListStore=Ext.getCmp("kc24List").store;
  		var kc24ListData=new Array(response.data.length); 		
  		for(var i=0;i<response.data.length;i++){		
  			kc24ListData[i]=new Ext.data.Record({});
  			kc24ListData[i].data.check=false;
  			kc24ListData[i].data.aaz107=(response.data[i])[9];
  			kc24ListData[i].data.eaz040="";
  			kc24ListData[i].data.aac003=(response.data[i])[1];
  			kc24ListData[i].data.aaz216=(response.data[i])[10];
  			kc24ListData[i].data.eac001=(response.data[i])[0];
  			kc24ListData[i].data.aac001=(response.data[i])[18];
  			kc24ListData[i].data.akc021=(response.data[i])[2];
  			kc24ListData[i].data.ake023=(response.data[i])[4];
  			kc24ListData[i].data.akc264=(response.data[i])[11];
  			kc24ListData[i].data.akc228=(response.data[i])[12];
  			kc24ListData[i].data.ake029=(response.data[i])[14];
  			kc24ListData[i].data.ake039=(response.data[i])[13];
  			kc24ListData[i].data.ake035=(response.data[i])[15];
  			kc24ListData[i].data.akb067=(response.data[i])[16];
  			kc24ListData[i].data.ake020=(response.data[i])[8];
  			kc24ListData[i].data.aae030=(response.data[i])[5];
  			kc24ListData[i].data.aae031=(response.data[i])[6];
  			kc24ListData[i].data.akc190=(response.data[i])[3]; 
  			kc24ListData[i].data.aka121=(response.data[i])[7]; 	
  			kc24ListData[i].data.elc007=(response.data[i])[17];	
  			kc24ListData[i].data.aae044=(response.data[i])[19];	
  			kc24ListData[i].data.ekz025=(response.data[i])[20];
  		}  
		kc24ListStore.removeAll();
  		kc24ListStore.add(kc24ListData);
  	}
  
	function save(){		
	  	var store = odin.ext.getCmp('kc24List').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{  	  	   
		  	odin.getGridJsonData("kc24List"); 	 
			odin.submit(document.ReturnApplyForm1,doSuccess,null); 
		}
	}

	function doSuccess(){
  		alert("申请成功");
  		odin.reset();
  	}
  
    function changeAke010_str(obj){
        var ake010_str=document.all.ake010_str.value;
        if(controlDate(obj,ake010_str.length)==false){
        	document.all.ake010_str.value="";
        }
    }
    
    function changeAke010_end(obj){
        var ake010_end=document.all.ake010_end.value;
        if(controlDate(obj,ake010_end.length)==false){
        	document.all.ake010_end.value="";
        }
    }
    
    
    


