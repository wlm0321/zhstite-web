	var saveflag=0;
	
	//保存
	function save(){
		if(saveflag==0){
			alert("请点击查询后再生成数据");
		}
		if(document.all.aae036bg.value != null && document.all.aae036bg.value != ""){
			odin.getGridJsonData("grid");
			odin.submit(document.all.LxpoRescueForm_sym,savesuccess,null);
		}
		else{
			alert("请输入年度");
		}
	}
	function savesuccess(){
		alert("生成数据成功");
		query();
	}
	function getInfoSuccess(response){
		saveflag=1;
//		alert(odin.encode(response.data));
		var gridStore=Ext.getCmp("grid").store;
			var rs=new Array(response.data.length);
			for(i=0;i<response.data.length;i++){
				rs[i]=new Ext.data.Record({});
					rs[i].data.jbsj=response.data[i].jbsj;
					rs[i].data.eke032=response.data[i].eke032
					rs[i].data.aac001=response.data[i].aac001;
	//				alert(response.data[i].aac001);
					rs[i].data.aae016 = response.data[i].aae016;
					rs[i].data.check = false;
					rs[i].data.aaz216=response.data[i].aaz216;
					rs[i].data.aac003=response.data[i].aac003;	
					rs[i].data.eac001=response.data[i].eac001;
					rs[i].data.aae135=response.data[i].aae135;
					rs[i].data.ekb065=response.data[i].ekb065;
					var lx=response.data[i].lx
					if(lx=='1'){
						rs[i].data.lx='政调企';
					}else if(lx=='2'){
						rs[i].data.lx='企业军转干';
					}else{
						rs[i].data.lx='离休配偶';
					}
					rs[i].data.aaz001=response.data[i].aaz001;
					rs[i].data.aab004=response.data[i].aab004;
					rs[i].data.aae036=odin.Ajax.formatDate(response.data[i].aae036);
	//				rs[i].data.aae036=response.data[i].aae036;
					rs[i].data.aae011=response.data[i].aae011;
					rs[i].data.aae013=response.data[i].aae013;
					rs[i].data.eaz050=response.data[i].eaz050;
					rs[i].data.eaz049=response.data[i].eaz049;
					rs[i].data.aae010=response.data[i].aae010;
					rs[i].data.aae009=response.data[i].aae009;
					rs[i].data.aaz002=response.data[i].aaz002;		
		     }
		    
		    gridStore.removeAll();
		 	gridStore.add(rs);
		
	}
	function clear(){
		odin.reset();
	}
	//查询待审核数据
	function query(){
		var dto={};
		 	dto.aae036bg=document.all.aae036bg.value.replace(/-/g,"");
		 	dto.aae036ed=document.all.aae036ed.value.replace(/-/g,"");
		 	dto.eac001=document.all.eac001.value;
		 	dto.eke084=document.all.eke084.value;
		 	dto.lx=document.all.lx.value;
//		 	dto.aae036bg=document.all.aae036bg.value;
//		 	dto.aae036ed=document.all.aae036ed.value;
//		 	dto.aae016=document.all.aae016.value;
			dto.eke054=document.all.eke054.value;
		getlxpoInfo(dto,getInfoSuccess,null);
	}
	function querysh(){
		var dto={};
		 	dto.eac001=document.all.eac001.value;
		 	dto.eke084=document.all.eke084.value;
		 	dto.lx=document.all.lx.value;
		 	dto.aae036bg=document.all.aae036bg.value.replace(/-/g,"");
		 	dto.aae036ed=document.all.aae036ed.value.replace(/-/g,"");
//		 	alert(document.all.aae036bg.value);
		 	dto.aae016=document.all.aae016.value;
		 	dto.eke054=document.all.eke054.value;
		getlxpoInfosh(dto,getInfoSuccess,null);
	}
	function auditsave(){
		if(document.all.aae016.value=='1'){
			alert("已审核通过的数据无需再次审核");
			return false;
		}
//		var dto={};
//			dto.aae016="1";//审核通过
//			dto.gridData=odin.getCheckGridToJsonData('grid');
//		audit(dto,auditsuccess,null);
		odin.getGridJsonData("grid");
		odin.submit(document.all.LxpoRescueForm_symaudit,auditsuccess,null);
	}
	function auditsuccess(response){
		alert("审核成功");
		odin.reset();
	}
	 
	function doTime(obj){
		var thisTime = obj.value.replace(/-/g,"");
		if(thisTime==""){
			obj.value="";
		}else{
			obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
		}	
	}
	
	function doAae031(obj){
		doTime(obj);
		if(obj.value==""){
			return false;
		}
		if(obj.value<document.all.aae030bg.value){
			alert("开始时间不能大于结束时间！");
			obj.value="";
		}
	}
	function doTimea(obj){
		var thisTime = obj.value.replace(/-/g,"");
		if(thisTime==""){
			obj.value="";
		}else{
			obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
		}	
	}
	
	function doAae031a(obj){
		doTime(obj);
		if(obj.value==""){
			return false;
		}
		if(obj.value<document.all.aae030bg.value){
			alert("开始时间不能大于结束时间！");
			obj.value="";
		}
	}
	
	function doTab(obj){
		if(window.event.keyCode == "0x09"){
			doTime(obj);
		}
	}
	function  changend(){
		document.all.eke054.value=document.all.aae036time.value;
		saveflag=0;
//		alert(document.all.eke054.value);
	}
	 

