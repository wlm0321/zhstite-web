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
			odin.alert("不能大于当前日期!");
			document.all.ake010_end.value=systime;
			}
		if((end!="")&&(startTime>end)){
			odin.alert("终止时间不能小于开始时间!");
			document.all.ake010_end.value="";
			}
		var endDate=document.all.ake010_end.value;
		}
	
	function query(){
		 
		if(document.all.aae016.value=="")
	  	    {
	  	       odin.alert("复核状态不能为空");
	  	       return false;   
	  	    }
	  	 if(document.all.auuser.value=="")
	  	    {
	  	       odin.alert("初审人不能为空");
	  	       return false;   
	  	    }
	  	 if(document.all.aae016.value=="1"||document.all.aae016.value=="2")
	  	    {
	  	       document.all.shtg.disabled=true;
//	  	       document.all.shbtg.disabled=true; 
	  	    }else{
	  	       document.all.shtg.disabled=false;
//	  	       document.all.shbtg.disabled=false;
	  	    }
	  	    
		odin.ext.getCmp('grid1').store.removeAll();
		var aac001=document.all.aac001.value;
//		var aka130=document.all.aka130.value;
		var aac003=document.all.aac003.value;
		var aae135=document.all.aae135.value;
		 
		var ake010_str=document.all.ake010_str.value;
		var ake010_end=document.all.ake010_end.value;
		var eac001=document.all.eac001.value;
		var benDTO = {};
		benDTO.aac003=aac003;
		benDTO.aae135=aae135;
		benDTO.aac001=aac001;
		benDTO.eac001=eac001;
//  		benDTO.aka130=aka130;
  		benDTO.aae016=document.all.aae016.value;
  		benDTO.flag=MDParam.param1;
  		 
  		benDTO.ake010_str=document.all.ake010_str.value;
		benDTO.ake010_end=document.all.ake010_end.value;
		benDTO.auuser=document.all.auuser.value;
  		queryExpMaster(benDTO,queryExpMasterSuccess,null); 			
  	}
  	
	function queryExpMasterSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.aab001=response.data[i].aab001;
  			grid1Data[i].data.aab004=response.data[i].aab004;
  			grid1Data[i].data.aab019=response.data[i].aab019;
  			grid1Data[i].data.eac001=response.data[i].eac001;
  			grid1Data[i].data.aac003=response.data[i].aac003;
  			grid1Data[i].data.aae135=response.data[i].aae135;
  			grid1Data[i].data.aac004=response.data[i].aac004;
  			grid1Data[i].data.amc020=odin.Ajax.formatDate(response.data[i].amc020);
  			grid1Data[i].data.amc026=response.data[i].amc026;
  			grid1Data[i].data.amc024=response.data[i].amc024;
  			grid1Data[i].data.opseno=response.data[i].opseno;
  		    grid1Data[i].data.aaz308=response.data[i].aaz308;
  			grid1Data[i].data.eac046=response.data[i].eac046;	
  			
//  		aae030 =response.data[i].aae030;
//  		aae031 =response.data[i].aae031;
// var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
// var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
//	
//  		
//  			grid1Data[i].data.aae030=a;
//  			grid1Data[i].data.aae031=b;
//  			
//  			grid1Data[i].data.akc021=response.data[i].akc021;
//  			grid1Data[i].data.aaz216=response.data[i].aaz216;
//  			grid1Data[i].data.akb081=response.data[i].akb081; 		
//  			grid1Data[i].data.aae044=response.data[i].aae044; 			
//  			grid1Data[i].data.akc228=response.data[i].akc228;
//  			grid1Data[i].data.ake051=response.data[i].ake051;
//  			grid1Data[i].data.eke060=response.data[i].eke060;
//  			grid1Data[i].data.elc007=response.data[i].elc007;
//  			grid1Data[i].data.aae283=response.data[i].aae283;
//  		//嘉兴加	
//  			grid1Data[i].data.akc264=response.data[i].akc264;
//  			grid1Data[i].data.akc253=response.data[i].akc253;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	
  	function save(){
  		 
		document.all.biaoji.value="1";
		var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   odin.alert("请选择数据");
	  	}else{
			odin.getGridJsonData("grid1");	 
            odin.submit(document.BenefitConfirmReverifyForm,doSuccess,null);  
		   } 
		 document.all.shtg.disabled=true;
	}
	function doSuccess(){
//  		alert("审核通过");
  		document.all.shtg.disabled=false;
  		query();

  	}
  	
  	function update(){
  		document.all.biaoji.value="2";
	  	var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   odin.alert("请选择数据");
	  	}else{  	  	     		
			odin.getGridJsonData("grid1");	 
            odin.submit(document.BenefitConfirmReverifyForm,doSuccess1,null);  
		}
		document.all.shbtg.disabled=true;    
	}
	function doSuccess1(){
  		odin.alert("审核不通过");
  		document.all.shbtg.disabled=false;
  		query();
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
	
	
	
	function opsenToDetail(aaz216,params,record){
	var aaz216=record.data.aaz216;
	return "<a href='javascript:showDetail("+aaz216+")'>费用明细</a>";
	
	}
	
	function showDetail(aaz216){
		var src=contextPath+"/pages/medicalmgmt/reimburseverify/ReimburseDetail.jsp?aaz216="+aaz216;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="报销费用明细";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}
  	

