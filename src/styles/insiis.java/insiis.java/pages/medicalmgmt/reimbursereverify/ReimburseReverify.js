	function checkRetrieAdminAudit(response){	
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
	
	function query(){
		 
		if(document.all.aae016.value==""&&MDParam.param2=="1"){
	  	       alert("复核状态不能为空");
	  	       return false;   
	  	 }
		if(document.all.aae020.value==""&&MDParam.param2=="2"){
	  	       alert("会审状态不能为空");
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
		var aka130=document.all.aka130.value;
		var aac003=document.all.aac003.value;
		var aae135=document.all.aae135.value;
		 
		var ake010_str=document.all.ake010_str.value;
		var ake010_end=document.all.ake010_end.value;
		var eac001=document.all.eac001.value;
		var qemDTO = {};
			qemDTO.aac003=aac003;
			qemDTO.aae135=aae135;
			qemDTO.aac001=aac001;
			qemDTO.eac001=eac001;
	  		qemDTO.aka130=aka130;
	  		qemDTO.aae016=document.all.aae016.value;
	  		qemDTO.aae020=document.all.aae020.value;
	  		qemDTO.flag=MDParam.param1;
	  		qemDTO.ake010_str=document.all.ake010_str.value;
			qemDTO.ake010_end=document.all.ake010_end.value;
  		queryExpMaster(qemDTO,queryExpMasterSuccess,null); 			
  	}
  	
	function queryExpMasterSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.eac001=response.data[i].eac001;
  			grid1Data[i].data.aac003=response.data[i].aac003;
  			grid1Data[i].data.aka130=response.data[i].aka130;
  			grid1Data[i].data.aaz216=response.data[i].aaz216;
  			grid1Data[i].data.aaz218=response.data[i].aaz218;
  			grid1Data[i].data.aaz217=response.data[i].aaz217;
  			grid1Data[i].data.ekc005=response.data[i].ekc005;	
  			grid1Data[i].data.aab004=response.data[i].aab004;	
  			aae030 =response.data[i].aae030;
  			aae031 =response.data[i].aae031;
 		var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
 		var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
		var eae020=null;
  		
  			grid1Data[i].data.aae030=a;
  			grid1Data[i].data.aae031=b;
  			
  			if(typeof(response.data[i].eke134)=='undefined'){
  				response.data[i].eke134=0;
  			}
  			if(typeof(response.data[i].eke133)=='undefined'){
  				response.data[i].eke133=0;
  			}
  			if(typeof(response.data[i].ake029)=='undefined'){
  				response.data[i].ake029=0;
  			}
  			if(typeof(response.data[i].eke048)=='undefined'){
  				response.data[i].eke048=0;
  			}
  			if(typeof(response.data[i].eke045)=='undefined'){
  				response.data[i].eke045=0;
  			}
  			if(typeof(response.data[i].eke046)=='undefined'){
  				response.data[i].eke046=0;
  			}
  			
  			grid1Data[i].data.akc021=response.data[i].akc021;
  			grid1Data[i].data.aaz216=response.data[i].aaz216;
  			grid1Data[i].data.akb081=response.data[i].akb081; 		
  			grid1Data[i].data.aae044=response.data[i].aae044; 			
  			grid1Data[i].data.akc228=response.data[i].akc228;
  			grid1Data[i].data.ake051=response.data[i].ake051;
  			grid1Data[i].data.eke060=response.data[i].eke060;
  			grid1Data[i].data.elc007=response.data[i].elc007;
  			grid1Data[i].data.opseno=response.data[i].opseno;
  			grid1Data[i].data.aae283=response.data[i].aae283;
  			grid1Data[i].data.akc264=response.data[i].akc264;
  			grid1Data[i].data.akc253=response.data[i].akc253;
  			grid1Data[i].data.eae020=response.data[i].eae020;
  			eae020=response.data[i].eae020;
  			if(eae020=='25'){
  				grid1Data[i].data.ake029=0;
  				grid1Data[i].data.eke133=accAdd(response.data[i].ake029,response.data[i].eke133);
  				grid1Data[i].data.eke134=response.data[i].eke134;
  			}else{
  				grid1Data[i].data.ake029=response.data[i].ake029;
  				grid1Data[i].data.eke133=response.data[i].eke133;
  				grid1Data[i].data.eke134=response.data[i].eke134;
  			}
  			grid1Data[i].data.dbbx=accAdd(response.data[i].eke133,response.data[i].eke134);
  			grid1Data[i].data.bcdb=accAdd(response.data[i].ake029,accAdd(response.data[i].eke133,response.data[i].eke134));
  			grid1Data[i].data.akb067=response.data[i].akb067;
  			grid1Data[i].data.aae011=response.data[i].aae011;
  			grid1Data[i].data.eaz003=response.data[i].eaz003;
  			grid1Data[i].data.aae014=response.data[i].aae014;
  			grid1Data[i].data.aae018=response.data[i].aae018;
  			grid1Data[i].data.eke045=response.data[i].eke045;
  			grid1Data[i].data.eke046=response.data[i].eke046;
  			grid1Data[i].data.eke048=response.data[i].eke048;
  			grid1Data[i].data.sbzj=Subtr(response.data[i].elc007,accAdd((accAdd(response.data[i].ake029,response.data[i].eke133)),response.data[i].eke134));
  			grid1Data[i].data.sbzj2=Subtr(response.data[i].elc007,accAdd((accAdd(response.data[i].ake029,response.data[i].eke133)),response.data[i].eke134));
  			grid1Data[i].data.aae008=response.data[i].aae008;
  			grid1Data[i].data.aae009=response.data[i].aae009;
  			grid1Data[i].data.aae010=response.data[i].aae010;
  			grid1Data[i].data.eaz050=response.data[i].eaz050;
  			grid1Data[i].data.aae145=response.data[i].aae145;
  			grid1Data[i].data.bcdb2=accAdd(response.data[i].ake029,accAdd(response.data[i].eke133,response.data[i].eke134));
  			grid1Data[i].data.hjbx2=response.data[i].elc007;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	
  	function save(){
  		 
  		if(MDParam.param1=='25'){
			document.all.flag.value="25";
  		}
  		else if(MDParam.param1=='0'){
  			//职工居保
			document.all.flag.value="0";
  		}else if(MDParam.param1=='2'){
  			//老办法
			document.all.flag.value="2";
  		}else{
  			document.all.flag.value="1";
  		}
  		
  		
  		if(MDParam.param2=='2'){
  			document.all.hsflag.value="1";
  		}
  		else{
  			document.all.hsflag.value="0";
  		}
		document.all.biaoji.value="1";
		var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	var k=0;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	       k+=1;
	  	    }
	  	}
	  	if(MDParam.param1=='25'&&k>1){
	  		alert("一次只允许审核一笔数据！");
	  		return false;
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
			odin.getGridJsonData("grid1");	 
            odin.submit(document.ReimburseReverifyForm,doSuccess,null);  
		   } 
		 document.all.shtg.disabled=true;
	}
	function doSuccess(){
 		alert("操作成功");
  		document.all.shtg.disabled=false;
  		query();

  	}
  	
  	function update(){
  		if(MDParam.param1=='25'){
			document.all.flag.value="25";
  		}
  		else{
			document.all.flag.value="1";
  		}
  		if(MDParam.param2=='2'){
  			document.all.hsflag.value="1";
  		}
  		else{
  			document.all.hsflag.value="0";
  		}
  		document.all.biaoji.value="2";
	  	var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	var k=0;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	       k+=1;
	  	    }
	  	}
	  	if(MDParam.param1=='25'&&k>1){
	  		alert("一次只允许审核一笔数据！");
	  		return false;
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{  	  	     		
			odin.getGridJsonData("grid1");	 
            odin.submit(document.ReimburseReverifyForm,doSuccess1,null);  
		}
		document.all.shbtg.disabled=true;    
	}
	function doSuccess1(){
  		alert("操作成功");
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
	
	//加法函数，用来得到精确的加法结果 
	//说明：javascript的加法结果会有误差，在两个浮点数相加的时候会比较明显。这个函数返回较为精确的加法结果。 
	//调用：accAdd(arg1,arg2) 
	//返回值：arg1加上arg2的精确结果 
	function accAdd(arg1,arg2){ 
		var r1,r2,m; 
		try{r1=arg1.toString().split(".")[1].length}catch(e){r1=0} 
		try{r2=arg2.toString().split(".")[1].length}catch(e){r2=0} 
		m=Math.pow(10,Math.max(r1,r2)) 
		return (arg1*m+arg2*m)/m 
	} 
	//给Number类型增加一个add方法，调用起来更加方便。 
	Number.prototype.add = function (arg){ 
		return accAdd(arg,this); 
	}

	function Subtr(arg1,arg2){
    	var r1,r2,m,n;
    	try{r1=arg1.toString().split(".")[1].length}catch(e){r1=0}
    	try{r2=arg2.toString().split(".")[1].length}catch(e){r2=0}
    	m=Math.pow(10,Math.max(r1,r2));
    	//last modify by deeka
    	//动态控制精度长度
    	n=(r1>=r2)?r1:r2;
    	return ((arg1*m-arg2*m)/m).toFixed(n);
	}
  	

