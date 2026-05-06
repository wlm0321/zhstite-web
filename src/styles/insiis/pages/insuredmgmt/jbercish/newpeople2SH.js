
	function startDate(obj){
		var start1=document.all.aae036_str.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae036_str.value="";
       	}
		var start=document.all.aae036_str.value;
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		if(start>sysdate){
			alert("不能大于当前日期!");  
			document.all.aae036_str.value=sysdate;
			}
		var startDate=document.all.aae036_str.value; 		
		}
		
	function endDate(obj){
		var start1=document.all.aae036_end.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae036_end.value="";
       	}
		var startTime=document.all.aae036_str.value;
		var end=document.all.aae036_end.value;
		var newdate=new Date();
		var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
		var d=newdate.getDate();d=(d <10?"0"+d:d);
		var systime=newdate.getFullYear()+"-"+m+"-"+d;
		if(end>systime){
			alert("不能大于当前日期!");
			document.all.aae036_end.value=systime;
			}
		if((end!="")&&(startTime>end)){
			alert("终止时间不能小于开始时间!");
			document.all.aae036_end.value="";
			}
		var endDate=document.all.aae036_end.value;
		}
	function query(){
		var qemDTO = {};
		qemDTO.aae036_str=document.all.aae036_str.value;
		qemDTO.aae036_end=document.all.aae036_end.value;
		qemDTO.biaoji=document.all.biaoji.checked;
		queryJBMaster(qemDTO,queryJBMasterSuccess,null); 	
  	}
  	
	function queryJBMasterSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.digest=response.data[i].digest;
  			grid1Data[i].data.aae011=response.data[i].aae011;
  			grid1Data[i].data.aae036=response.data[i].aae036;
  			grid1Data[i].data.opseno=response.data[i].opseno;
  			grid1Data[i].data.aaz002=response.data[i].aaz002;
  			grid1Data[i].data.aac001=response.data[i].aac001;
  			grid1Data[i].data.aac003=response.data[i].aac003;
  			grid1Data[i].data.eac001=response.data[i].eac001;
  			grid1Data[i].data.aae135=response.data[i].aae135;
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
	  	document.all.flag.value="1";
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
	  	 
			odin.getGridJsonData("grid1");	 
				   
            odin.submit(document.erciform,doSuccess,null);  
		   } 
		
	}
 function doSuccess(){
 		alert("操作成功");
 odin.reset();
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
				   
            odin.submit(document.erciform,doSuccess3,null);  
		   }   
	}
	 function doSuccess3(){
 		alert("操作成功");
 odin.reset();
  	}
	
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
	 	function clear(){
		odin.reset();
  	}
  		function compute(){

  	}
  		function excuteExcel(){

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
  	

