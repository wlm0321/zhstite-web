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
		var heDTO = {};
		heDTO.aac003=document.all.aac003.value;
		heDTO.aae135=document.all.aae135.value;
		heDTO.aae016=document.all.aae016.value;
		heDTO.eac001=document.all.eac001.value;
  		heDTO.ake010_str=document.all.ake010_str.value;
  		heDTO.ake010_end=document.all.ake010_end.value;
  		queryInfo(heDTO,queryInfoSuccess,null); 			
  	}
  	
	function queryInfoSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.ekz031=(response.data[i])[0];
  			grid1Data[i].data.eac001=(response.data[i])[1];
  			grid1Data[i].data.aac003=(response.data[i])[2];
  			grid1Data[i].data.akc021=(response.data[i])[3];
  			grid1Data[i].data.eke083=(response.data[i])[4];
  			grid1Data[i].data.aae011=(response.data[i])[5];	
  			grid1Data[i].data.aae036= odin.Ajax.formatDateTime((response.data[i])[6]).substr(0,10);	
  			//var date1 = (response.data[i])[6];
			//var yy = date1.toString().substr(0,4);
			//var mm= date1.toString().substr(4,2);
			//var dd= date1.toString().substr(6);
			//var sysdate=yy+"-"+mm+"-"+dd;
			//grid1Data[i].data.aae036=sysdate;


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
            odin.submit(document.HrEnterAccountVerifyForm,doSuccess,null);  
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
            odin.submit(document.HrEnterAccountVerifyForm,doSuccess1,null);  
		}    
	}
	function doSuccess1(){
  		alert("审核不通过");
  		query();
  	}

