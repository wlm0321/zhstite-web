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
			odin.alert("不能大于当前日期!");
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
		
		odin.ext.getCmp('grid1').store.removeAll();
		var aac001=document.all.aac001.value;
//		//var aka130=document.all.aka130.value;
		var aka130="52";
		var aac003=document.all.aac003.value;
		var aae135=document.all.aae135.value;
//		 
		var ake010_str=document.all.ake010_str.value;
		var ake010_end=document.all.ake010_end.value;
		var eac001=document.all.eac001.value;
		var bfDTO = {};
		bfDTO.aac003=aac003;
		bfDTO.aae135=aae135;
		bfDTO.aac001=aac001;
		bfDTO.eac001=eac001;
  		bfDTO.aka130=aka130;
//  		bfDTO.aae016=document.all.aae016.value;
  		bfDTO.flag=MDParam.param1;
  		bfDTO.ake010_str=document.all.ake010_str.value;
		bfDTO.ake010_end=document.all.ake010_end.value;
  		BenfitverifyQuery(bfDTO,BenfitverifyQuerySuccess,query123); 			
  	}
  	function query123(response){
  		alert();
  		odin.showErrorMessage(response);
	   //odin.reset();
  	}
	function BenfitverifyQuerySuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check = true;
  			grid1Data[i].data.aac001=response.data[i].aac001;
  			grid1Data[i].data.aaz217=response.data[i].aaz217;
  			grid1Data[i].data.aaz218=response.data[i].aaz218;
  			grid1Data[i].data.eac001=response.data[i].eac001;
  			grid1Data[i].data.aac003=response.data[i].aac003;
  			grid1Data[i].data.aae135=response.data[i].aae135;
  			grid1Data[i].data.akc021=response.data[i].akc021;
  			grid1Data[i].data.akc196=response.data[i].akc196;
  			grid1Data[i].data.amc028=response.data[i].amc028;
  			grid1Data[i].data.aka130=response.data[i].aka130;
  			grid1Data[i].data.amc020=response.data[i].amc020;
  			grid1Data[i].data.elc007=response.data[i].elc007;
  			grid1Data[i].data.amc026=response.data[i].amc026;
  			grid1Data[i].data.aaz001=response.data[i].aaz001;
  			grid1Data[i].data.aaz159=response.data[i].aaz159;
  		 	grid1Data[i].data.eac046=0;
  		 	grid1Data[i].data.amc027="1";
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	 
  	function calBenefit(){
		 var selectListStore=Ext.getCmp("grid1").store;
		 var choose=false;
		 for(i=0;i<selectListStore.data.length;i++){  
  			var check = selectListStore.data.itemAt(i).get('check');
  			if(check == true){
  			  choose=true;
  			}
  		}
  		if(choose==false){
  			odin.alert("请选择数据再计算");
  			return;
  		}
		odin.getGridJsonData("grid1");	
		var grid1Data = document.all.grid1Data.value; 
		count1(grid1Data,Countsuc,Countfail);
	}
	
	function Countsuc(response){
		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
//  			var check =response.data[i].check;
//  			if (check){
//  			grid1Data[i].data.check =true;}
//  			else{
//  				grid1Data[i].data.check =false;
//  			}
			grid1Data[i].data.check=response.data[i].check;
  			grid1Data[i].data.aac001=response.data[i].aac001;
  			grid1Data[i].data.aaz217=response.data[i].aaz217;
  			grid1Data[i].data.aaz218=response.data[i].aaz218;
  			grid1Data[i].data.eac001=response.data[i].eac001;
  			grid1Data[i].data.aac003=response.data[i].aac003;
  			grid1Data[i].data.aae135=response.data[i].aae135;
  			grid1Data[i].data.akc021=response.data[i].akc021;
  			grid1Data[i].data.akc196=response.data[i].akc196;
  			grid1Data[i].data.amc028=response.data[i].amc028;
  			grid1Data[i].data.aka130=response.data[i].aka130;
  			grid1Data[i].data.amc020=response.data[i].amc020;
  			grid1Data[i].data.elc007=response.data[i].elc007;
  			grid1Data[i].data.amc026=response.data[i].amc026;
  		 	grid1Data[i].data.eac046=response.data[i].eac046;
  		 	grid1Data[i].data.aaz001=response.data[i].aaz001;
  			grid1Data[i].data.aaz159=response.data[i].aaz159;
  		 	grid1Data[i].data.amc027=response.data[i].amc027;
  		 	grid1Data[i].data.emc001=response.data[i].emc001;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  		choose=false
	}
	
	function Countfail(){
		odin.showErrorMessage(response);
	    odin.reset();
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
	  	   odin.alert("请选择数据");
	  	}else{
			odin.getGridJsonData("grid1");	 
            odin.submit(document.benefitverifilyForm,doSuccess,null);  
		   } 
	}
	function doSuccess(){
  		odin.alert("审核通过");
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
            odin.submit(document.MedFeereimbursereverifyForm,doSuccess1,null);  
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
	

