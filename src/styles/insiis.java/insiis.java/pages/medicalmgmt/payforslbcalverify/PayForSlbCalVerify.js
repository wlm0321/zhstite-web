	function checkRetrieAdminAudit(response)
    {	
    	var aac001;
    	aac001=response.aac001;
    	document.all.aac001.value=aac001;
    }
	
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
	
	function onQuery(){
		if(document.all.aae016.value=="")
	  	    {
	  	       alert("复核状态不能为空");
	  	       return false;   
	  	    }
	  	 if(document.all.aae016.value=="1"||document.all.aae016.value=="2")
	  	    {
	  	       document.all.shtg.disabled=true;
	  	       document.all.shbtg.disabled=true; 
	  	    }else{
	  	       document.all.shtg.disabled=false;
	  	       document.all.shbtg.disabled=false;
	  	    }
		odin.ext.getCmp('grid1').store.removeAll();
		var aac001=document.all.aac001.value;
		 
	 
	 
		var qemDTO = {};
	 

	 
		qemDTO.aae001=document.all.aae001.value;
  		qemDTO.eke103=document.all.eke103.value;
  		qemDTO.aae016=document.all.aae016.value;
  	 
  		query(qemDTO,queryExpMasterSuccess,null); 			
  	}
  	
	function queryExpMasterSuccess(response){
  			var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			 
  			grid1Data[i].data.ekz009=response.data[i][0];
  			grid1Data[i].data.elc007=response.data[i][1];
  			grid1Data[i].data.aae133=response.data[i][2];
  			grid1Data[i].data.aae136=response.data[i][3];
  		  
  			grid1Data[i].data.eke103=response.data[i][4];	
  			grid1Data[i].data.eac001=response.data[i][5];
  			grid1Data[i].data.aae001=response.data[i][6];
  		 
  				grid1Data[i].data.aab004=response.data[i][7];
  				grid1Data[i].data.opseno=response.data[i][8];
  				grid1Data[i].data.aac003=response.data[i][9];
  				grid1Data[i].data.aab0041=response.data[i][10];
  				grid1Data[i].data.aae044=response.data[i][11];
  		
  			 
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
            odin.submit(document.PayForSlbcalVerify1Form,doSuccess,null);  
		   } 
		 document.all.shtg.disabled=true;
	}
	function doSuccess(){
  		alert("审核通过");
  		document.all.shtg.disabled=false;
  				var qemDTO = {};
	 

		 
		qemDTO.aae001=document.all.aae001.value;
  		 qemDTO.eke103=document.all.eke103.value;
  		qemDTO.aae016=document.all.aae016.value;
  	 
  		query(qemDTO,queryExpMasterSuccess,null); 	

  	}
  	
  	
  function	print1(){
  	var dd=0;
  	var cc="汇总";
  if (document.all.eke103.value.replace(/(^\s*)|(\s*$)/g, "").length<1)	{
  	
  }else{
  if (document.all.eke103.value=='1'){
  	cc="(局计财处下发)";
  }else{
  	cc="(从工资中下发)";
  }
  	 dd=document.all.eke103.value;
  }
  	
  		 odin.reportPrint("JX03030016","Q001","LX "+dd+" WB "+cc+" KSSJ  "+document.all.aae001.value );  
  	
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
            odin.submit(document.PayForSlbcalVerify1Form,doSuccess1,null);  
		}
		document.all.shbtg.disabled=true;    
	}
	function doSuccess1(){
  		alert("审核不通过");
  		document.all.shbtg.disabled=false;
  			var qemDTO = {};
	 

	 
		qemDTO.aae001=document.all.aae001.value;
  		 qemDTO.eke103=document.all.eke103.value;
  		qemDTO.aae016=document.all.aae016.value;
  	 
  		query(qemDTO,queryExpMasterSuccess,null); 	
  	}
    //////////////////获取业务的操作日志////////////////////////////
	//function getOpsenoInfo(grid,rowIndex,e){
	//	var aka030=grid.store.data.itemAt(rowIndex).get("aka030");
		//if(aka030=='4'){
	 //       var opseno=grid.store.data.itemAt(rowIndex).get("opseno");
	//        showOriOpLog(opseno);
	   // }else{
	    //	var aaz216=grid.store.data.itemAt(rowIndex).get("aaz216");
		//	return "<a href='javascript:showDetail("+aaz216+")'>费用明细</a>";
	   // }
	//}
	function getOpsenoInfo(grid, rowIndex, colIndex, event){
		var opseno = grid.store.getAt(rowIndex).get('opseno');
		doOpenMoreInfoTab(opseno);
	}
    ///////////////////界面还原///////////////////////////
	/*function showOriOpLog(opseno){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}*/
	function doOpenMoreInfoTab(opseno){
		var src=contextPath+"/common/auditAction.do?method=getOriSource&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="businessOldPage";
		var atitle="业务原始界面";
		var tab=tabs.getItem(aid);        
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);  
	}
	
	
	
 

