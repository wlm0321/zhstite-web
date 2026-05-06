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
	
	function openHospitalInfoCommonQuery(){
  	    var aac001=document.all.aac001.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?value="+aac001+"",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
		if(rs){
			document.all.akb020.value=rs.aae044;
			document.all.aaz107.value=rs.aaz107;
		}	
	}
	
	function query(){
		var ake010_str=document.all.ake010_str.value;
		var ake010_end=document.all.ake010_end.value;
		var eac001=document.all.eac001.value;
		var aac001=document.all.aac001.value;
		var aka130=document.all.aka130.value;
		var aaz107=document.all.aaz107.value;
		var akc190=document.all.akc190.value;
		var qemDTO = {};
		qemDTO.ake010_str=document.all.ake010_str.value;
		qemDTO.ake010_end=document.all.ake010_end.value;
		qemDTO.eac001=document.all.eac001.value;
		qemDTO.aac001=document.all.aac001.value;
  		qemDTO.aka130=document.all.aka130.value;
  		qemDTO.aaz107=document.all.aaz107.value;
  		qemDTO.akc190=document.all.akc190.value;
  		findExpMaster(qemDTO,queryExpMasterSuccess,null); 			
  	}
  	
	function queryExpMasterSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.eac001=response.data[i].eac001;
  			grid1Data[i].data.aac003=response.data[i].aac003;
  			grid1Data[i].data.akc190=response.data[i].akc190;
  			grid1Data[i].data.ekc005=response.data[i].ekc005;	
  			grid1Data[i].data.aae030=response.data[i].aae030;
  			grid1Data[i].data.aae031=response.data[i].aae031;
  			grid1Data[i].data.aaz217=response.data[i].aaz217;
  			grid1Data[i].data.aaz216=response.data[i].aaz216;
  			grid1Data[i].data.akb081=response.data[i].akb081; 			
  			grid1Data[i].data.akc228=response.data[i].akc228;
  			grid1Data[i].data.ake051=response.data[i].ake051;
  			grid1Data[i].data.akb067=response.data[i].akb067;
  			grid1Data[i].data.opseno=response.data[i].opseno;
  			grid1Data[i].data.elc007=response.data[i].elc007;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	 
  	 function save(){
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
            odin.submit(document.ReimburseBackoutForm,doSuccess,null);  
		   }
		document.all.shbtg.disabled=true; 
	}
	function doSuccess(){
  		alert("回退成功");
  		odin.reset();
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
  	 

