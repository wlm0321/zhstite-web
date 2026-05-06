	  
	
	
	    
	function init(){
		var dto = {};
		dto.flag="0";
		getSendCycle(dto,succfun,failfun,true,true)
		
	
		
	}
	
	function failfun(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
    
    
    var org;
    var orgtime;
    function succfun(response){
        org=new Array();
        orgtime= new Array();
        var collectStore=Ext.getCmp("smcyc").store;
  		 var collectData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			collectData[i]=new Ext.data.Record({});
  			
            collectData[i].data.sbtype=response.data[i].sbtype;
           
            collectData[i].data.sbname=response.data[i].sbname;	
            collectData[i].data.sbid=response.data[i].sbid;
            collectData[i].data.sbcyc=response.data[i].sbcyc;
            
            collectData[i].data.exectime=odin.Ajax.formatDate(response.data[i].exectime);
          
            if(response.data[i].nextexectime!=null){
               collectData[i].data.nextexectime=odin.Ajax.formatDate(response.data[i].nextexectime);
            }
           
            collectData[i].data.procename=response.data[i].procename;
            collectData[i].data.flag=response.data[i].flag;
            /*
            var flag=response.data[i].flag;
            if(flag=="0"){
                collectData[i].data.flag="未发送";
            }else if(flag=="1"){
                collectData[i].data.flag="已发送";
            }
             */
            org[i]=response.data[i].sbcyc;
            
            orgtime[i]=odin.Ajax.formatDate(response.data[i].exectime);
           
  		} 
  		
  		collectStore.removeAll();
  		collectStore.add(collectData);  
  		
  		
    		
    }
	function save(){
	   var j=0;
	   var listData = new Array();
	   var smcycStore=Ext.getCmp("smcyc").store;
	   var count=0;
  		   for(var i=0;i<smcycStore.data.length;i++){
  		       if(smcycStore.data.itemAt(i).get('check')==true&&smcycStore.data.itemAt(i).get('flag')=="1"){
  		          alert("已经发送了不能重新发送");
  		          return false;
  		       }
  		       if(smcycStore.data.itemAt(i).get('check')==true&&smcycStore.data.itemAt(i).get('flag')=="0"){
  		          count=parseInt(count)+1;
  		         
  		          listData[j]={};
  		         
  				  listData[j].sbtype=smcycStore.data.itemAt(i).get('sbtype');
  				  listData[j].sbname=smcycStore.data.itemAt(i).get('sbname');
  				  listData[j].sbid=smcycStore.data.itemAt(i).get('sbid');
  				  listData[j].sbcyc=smcycStore.data.itemAt(i).get('sbcyc');
  				  j++;
  				
  		          
  		       }
  						 			
  		   }
  		   
  		   
  		if(count=="0"){
  		  alert("请选择要发送的业务！");
  		  return false;
  		}
  		
  		 var gridJsonStr = Ext.util.JSON.encode(listData);
         document.all.smcycData.value = gridJsonStr;
  		/*
  		
  	   var benefitListStore=Ext.getCmp("list").store;
    	
		var j=0;
		var total = 0;
		var listData = new Array();
		for(i=0;i<benefitListStore.data.length;i++){  
  			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
  				var eae034 = benefitListStore.data.itemAt(i).get('eae034');
  				if(eae034==null||eae034==""){
  					alert("表格中存在“调整金额”为空或“0”的人员,不能保存！");
  					return;
  				}
  				if(Math.round(parseFloat(eae034)*100)/100 == 0){
  					alert("表格中存在“调整金额”为空或“0”的人员,不能保存！");
  					return;
  				}
  				listData[j]={};
  				listData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
  				listData[j].eae034=benefitListStore.data.itemAt(i).get('eae034');
  				j++;
  				total += Math.round(parseFloat(benefitListStore.data.itemAt(i).get('eae034'))*100)/100;
  			}
  		}  	
		
        var gridJsonStr = Ext.util.JSON.encode(listData);
        document.all.itemsData.value = gridJsonStr;
  		*/
  		
  		
  		//odin.ext.getCmp('smcyc').stopEditing();
  	    //odin.getGridJsonData("smcyc"); 
  	 
  		
  		odin.submit(document.SendCycleForm, saveSuccess,savefail, null);
	
	}
	
  function saveSuccess(){
    alert("发送成功");
    odin.reset();
  
   }
   
  function savefail(response){
	  odin.showErrorMessage(response);
	  odin.reset();
	}
	
	function change(e){
	   /*
	    var grid = e.grid;
	    alert(grid);
        var record = e.record;
        alert(record);
        var field = e.field;
        alert(field);
        var originalValue = e.originalValue;
        alert(originalValue);
        var value = e.value;
        var row = e.row;
        var column = e.column;
        cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aae140 = rowData.get('flag');
        var aab033 = rowData.get('sbtype');
       */
       var column =e.column;
      
       var record = e.record;
       var grid = e.grid;
       var value = e.value;
      
       var row = e.row;
       var rowData = grid.store.getAt(row);
       var exectime= rowData.get('exectime');
       var date=new Date(""+exectime);
       var nowtime= date.format('Ymd');//修改后的时间 
       //原来的时间
       var originalValue = e.originalValue;
     
       var sbid= rowData.get('sbid');
       var flag =rowData.get('flag');
       var sbcyc =rowData.get('sbcyc');
       var dto={};
      
       
       if(column=="6"){
       var time =originalValue.substr(0,4)+""+originalValue.substr(5,2)+""+originalValue.substr(8,2);
         if(flag=="1"){
           alert("已经发送的短信不能修改时间！");
           return false;
         }
         dto.exectime1=nowtime;
         dto.sbid=sbid;
         dto.sbcyc=sbcyc;
         dto.sbtype="01";
          if(parseInt(time)==parseInt(nowtime)){
         
         }else{
         
         updateCycle(dto,updateSuccfun,updateFailfun,true,true)
         }
       }
       
       if(column=="5"){
         if(flag=="1"){
           alert("已经发送的短信不能修改周期！");
           return false;
         }
         dto.exectime1=exectime;
         dto.sbid=sbid;
         dto.sbcyc=sbcyc;
         dto.sbtype="02";
         if(parseInt(originalValue)==parseInt(sbcyc)){
         }else{
          updateCycle(dto,updateSuccfun,updateFailfun,true,true)
         }
       }
       
      
       
     
       
     
	}
	function updateSuccfun(response){
	  alert("修改成功！");
	  odin.reset();
	}
	
	function updateFailfun(response){
	  odin.showErrorMessage(response);
	  odin.reset();
	}
	
	
	
	function clear(){
	   odin.reset();
	}
	
	
	 
	  
	function savechange(){
	   
	   var k=0;
	   var j=0;
	   var listData = new Array();
	   
	   var smcycStore=Ext.getCmp("smcyc").store;
	   var count=0;
	  
  		   for(var i=0;i<smcycStore.data.length;i++){
  		       if(smcycStore.data.itemAt(i).get('check')==true&&smcycStore.data.itemAt(i).get('flag')=="1"){
  		          alert("已经发送了不能重新发送");
  		          return false;
  		       }
  		       if(smcycStore.data.itemAt(i).get('check')==true&&smcycStore.data.itemAt(i).get('flag')=="0"){
  		          count=parseInt(count)+1;
  		         
  		          listData[j]={};
  				  listData[j].exectime=smcycStore.data.itemAt(i).get('exectime');
  				  listData[j].nextexectime=smcycStore.data.itemAt(i).get('nextexectime');
  				  listData[j].sbid=smcycStore.data.itemAt(i).get('sbid');
  				  listData[j].sbcyc=smcycStore.data.itemAt(i).get('sbcyc');
  				  j++;
  				  
  				  var original=org[i];
  				  var newsbcyc=smcycStore.data.itemAt(i).get('sbcyc');
  				  var originaltime=orgtime[i];
  				  var newexectime=smcycStore.data.itemAt(i).get('exectime');
  			     
  				  if((original==newsbcyc)&&(originaltime==newexectime)){
  				  
  				  }else{
  				    k=1;
  				  }
  				  
  		          
  		       }
  						 			
  		   }
  		   
  		
  		   
  		   
  		if(count=="0"){
  		  alert("请选择要维护的业务！");
  		  return false;
  		}
  		
  		if(k==0){
  		  alert("未做任何修改，不需要保存！");
  		  return false;
  		}
  		
  		
  		 var dto={};
  		 
  		 var gridJsonStr = Ext.util.JSON.encode(listData);
         dto.smcycData = gridJsonStr;
         updateCycle(dto,updateSuccfun,updateFailfun,true,true)
	
	}
	
	


