	function startDate(obj){
		var start1=document.all.ake010_str.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.ake010_str.value="";
       	}
		var start=document.all.ake010_str.value;
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		if(start>sysdate){
			alert("不能大于当前日期!");
			document.all.ake010_str.value=sysdate;
			}
		var startDate=document.all.ake010_str.value; 		
		}
	function endDate(obj){
		var start1=document.all.ake010_end.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.ake010_end.value="";
       	}
		var startTime=document.all.ake010_str.value;
		var end=document.all.ake010_end.value;
		var newdate=new Date();
		var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
		var d=newdate.getDate();d=(d <10?"0"+d:d);
		var systime=newdate.getFullYear()+"-"+m+"-"+d;
		if(end>systime){
			alert("不能大于当前日期!");
			document.all.ake010_end.value=systime;
			}
		if((end!="")&&(startTime>end)){
			alert("终止时间不能小于开始时间!");
			document.all.ake010_end.value="";
			}
		var endDate=document.all.ake010_end.value;
		}
	
	function query(){
		var eac001=document.all.eac001.value;
		var ake010_str=document.all.ake010_str.value;
		var ake010_end=document.all.ake010_end.value;
		var imDTO = {};
		imDTO.aac003=document.all.aac003.value;
  		imDTO.aae135=document.all.aae135.value;
		imDTO.eac001=document.all.eac001.value;
  		imDTO.ake010_str=document.all.ake010_str.value;
  		imDTO.ake010_end=document.all.ake010_end.value;
  		queryInfo(imDTO,queryInfoSuccess,null); 			
  	}
  	
	function queryInfoSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.aka130=(response.data[i])[0];
  			grid1Data[i].data.eac001=(response.data[i])[1];
  			grid1Data[i].data.aac003=(response.data[i])[2];
  			grid1Data[i].data.akc021=(response.data[i])[3];
  			grid1Data[i].data.aae044=(response.data[i])[4];
  			grid1Data[i].data.aae030=(response.data[i])[5];	
  			grid1Data[i].data.ekz030=(response.data[i])[6];	
  			grid1Data[i].data.akb081=(response.data[i])[7];
  			grid1Data[i].data.ekz027=(response.data[i])[8];
  			grid1Data[i].data.elc007=(response.data[i])[9];
  			grid1Data[i].data.aae011=(response.data[i])[10];	
  			grid1Data[i].data.aae036= odin.Ajax.formatDateTime((response.data[i])[11]).substr(0,10);
  			grid1Data[i].data.opseno=(response.data[i])[12];
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	 
  	 function save(){
		document.all.flag.value="1";
		var store = odin.ext.getCmp('grid1').store;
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
			odin.getGridJsonData("grid1");	 
            odin.submit(document.InjMatVerifyForm,doSuccess,null);  
		   } 
	}
	function doSuccess(){
  		alert("审核通过");
  		query();
  	}
  	
  	function update(){
  		document.all.flag.value="2";
	  	var store = odin.ext.getCmp('grid1').store;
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
			odin.getGridJsonData("grid1");	 
            odin.submit(document.InjMatVerifyForm,doSuccess1,null);  
		}    
	}
	function doSuccess1(){
  		alert("审核不通过");
  		query();
  	}
  	
  	//////////////////获取业务的操作日志////////////////////////////
	function getOpsenoInfo(grid,rowIndex,e){
        var opseno=grid.store.data.itemAt(rowIndex).get("opseno");
        showOriOpLog(opseno);
	}
    ///////////////////界面还原///////////////////////////
	function showOriOpLog(opseno){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}

