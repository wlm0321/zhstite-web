	
	
	//保存
	function save(){
		if(document.all.aae001.value != null && document.all.aae001.value != ""){
			odin.submit(document.all.jzgzdqRescueForm,savesuccess,null);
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
		var gridStore=Ext.getCmp("grid").store;
			gridStore.removeAll();
		if (response.data.kc33list.length>0 && document.all.eaz051f.value=='1' ) {
			var rs=new Array(response.data.kc33list.length);
			for(i=0;i<response.data.kc33list.length;i++){
				rs[i]=new Ext.data.Record({});
				rs[i].data.aae016=response.data.kc33list[i][0].aae016;
				rs[i].data.aaz216=response.data.kc33list[i][0].aaz216;
				rs[i].data.aac003=response.data.kc33list[i][1].aac003;
				rs[i].data.eac001=response.data.kc33list[i][1].eac001;
				rs[i].data.aae135=response.data.kc33list[i][1].aae135;
				rs[i].data.eke032=response.data.kc33list[i][0].eke032;
				rs[i].data.akc264=response.data.kc33list[i][0].akc264;
				//rs[i].data.eaz051=document.all.eaz051_1.value;
				if(document.all.eaz051f.value=='1'){
					rs[i].data.eaz051='1';
					//document.all.eaz050.value=document.all.eaz051_1.value;
				}else{
					rs[i].data.eaz051='2';
					//document.all.eaz050.value=document.all.eaz051_1.value;
				}
				var lx=response.data.kc33list[i][0].lx
				if(lx=='1'){
					rs[i].data.lx='政调企';
				}
				else{
					rs[i].data.lx='企业军转干';
				}
				rs[i].data.aaz001=response.data.kc33list[i][0].aaz001;
				rs[i].data.aab004=response.data.kc33list[i][3].aab004;
				rs[i].data.aae036=odin.Ajax.formatDate(response.data.kc33list[i][0].aae036);
				rs[i].data.aae011=response.data.kc33list[i][2].operatorname;
				rs[i].data.aae013=response.data.kc33list[i][0].aae013;
				rs[i].data.aae116=response.data.kc33list[i][4].aae116;
				
				if(rs[i].data.aae116=='0'){
					rs[i].data.aae116='正常发放';
				}else if(rs[i].data.aae116=='1'){
					rs[i].data.aae116='暂停发放';
				}else{
					rs[i].data.aae116='终止发放';
				}
//				if(response.data.kc33list[i][0].eke084=='1'){
//					rs[i].data.eaz051='1';
				if(response.data.kc33list[i][4]!=null){
					var aae008=response.data.kc33list[i][4].aae008;
					if(aae008=='1000'){
						rs[i].data.aae008='工商银行';
					}else if(aae008=='2000'){
						rs[i].data.aae008='秀洲农业银行';
					}else if(aae008=='3000'){
						rs[i].data.aae008='建设银行';
					}else if(aae008=='2020'){
						rs[i].data.aae008='市农业银行';
					}else if(aae008=='9100'){
						rs[i].data.aae008='招商银行';
					}else if(aae008=='2010'){
						rs[i].data.aae008='农行中山支行';
					}else if(aae008=='4000'){
						rs[i].data.aae008='中国银行';
					}else if(aae008=='5000'){
						rs[i].data.aae008='禾城合作银行';
					}else if(aae008=='6000'){
						rs[i].data.aae008='邮政储蓄';
					}else if(aae008=='7000'){
						rs[i].data.aae008='嘉兴银行';
					}else if(aae008=='8000'){
						rs[i].data.aae008='上海银行';
					}else if(aae008=='9000'){
						rs[i].data.aae008='交通银行';
					}else if(aae008=='9200'){
						rs[i].data.aae008='浦发银行';
					}
					rs[i].data.aae010=response.data.kc33list[i][4].aae010;
					rs[i].data.aae009=response.data.kc33list[i][4].aae009;
					if(rs[i].data.aae009==""||rs[i].data.aae009==null){
						rs[i].data.aae009=response.data.kc33list[i][4].eac014;
					}
				}
		     }
		 	gridStore.add(rs);
		}else if (response.data.kc33list.length>0 && document.all.eaz051f.value=='2') {
			
			var rs=new Array(response.data.kc33list.length);
			for(i=0;i<response.data.kc33list.length;i++){
				rs[i]=new Ext.data.Record({});
				rs[i].data.aae016=response.data.kc33list[i][0].aae016;
				rs[i].data.aaz216=response.data.kc33list[i][0].aaz216;
				rs[i].data.aac003=response.data.kc33list[i][1].aac003;
				rs[i].data.eac001=response.data.kc33list[i][1].eac001;
				rs[i].data.aae135=response.data.kc33list[i][1].aae135;
				rs[i].data.eke032=response.data.kc33list[i][0].eke032;
				rs[i].data.akc264=response.data.kc33list[i][0].akc264;
				if(document.all.eaz051f.value=='1'){
					rs[i].data.eaz051='1';
					//document.all.eaz050.value=document.all.eaz051_1.value;
				}else{
					rs[i].data.eaz051='2';
					//document.all.eaz050.value=document.all.eaz051_1.value;
				}
				var lx=response.data.kc33list[i][0].lx
				if(lx=='1'){
					rs[i].data.lx='政调企';
				}
				else{
					rs[i].data.lx='企业军转干';
				}
				rs[i].data.aaz001=response.data.kc33list[i][0].aaz001;
				rs[i].data.aab004=response.data.kc33list[i][3].aab004;
				rs[i].data.aae036=odin.Ajax.formatDate(response.data.kc33list[i][0].aae036);
				rs[i].data.aae011=response.data.kc33list[i][2].operatorname;
				rs[i].data.aae013=response.data.kc33list[i][0].aae013;
				rs[i].data.aae116=response.data.kc33list[i][5].aae116;
				if(rs[i].data.aae116=='0'){
					rs[i].data.aae116='正常发放';
				}else if(rs[i].data.aae116=='1'){
					rs[i].data.aae116='暂停发放';
				}else{
					rs[i].data.aae116='终止发放';
				}
//				if(response.data.kc33list[i][0].eke084=='1'){
//					rs[i].data.eaz051='2';
				if(response.data.kc33list[i][4]!=null){
					var aae008=response.data.kc33list[i][4].aae008;
					if(aae008=='1000'){
						rs[i].data.aae008='工商银行';
					}else if(aae008=='2000'){
						rs[i].data.aae008='秀洲农业银行';
					}else if(aae008=='3000'){
						rs[i].data.aae008='建设银行';
					}else if(aae008=='2020'){
						rs[i].data.aae008='市农业银行';
					}else if(aae008=='9100'){
						rs[i].data.aae008='招商银行';
					}else if(aae008=='2010'){
						rs[i].data.aae008='农行中山支行';
					}else if(aae008=='4000'){
						rs[i].data.aae008='中国银行';
					}else if(aae008=='5000'){
						rs[i].data.aae008='禾城合作银行';
					}else if(aae008=='6000'){
						rs[i].data.aae008='邮政储蓄';
					}else if(aae008=='7000'){
						rs[i].data.aae008='嘉兴银行';
					}else if(aae008=='8000'){
						rs[i].data.aae008='上海银行';
					}else if(aae008=='9000'){
						rs[i].data.aae008='交通银行';
					}else if(aae008=='9200'){
						rs[i].data.aae008='浦发银行';
					}
					rs[i].data.aae010=response.data.kc33list[i][4].aae010;
					rs[i].data.aae009=response.data.kc33list[i][4].aae009;
					if(rs[i].data.aae009==""||rs[i].data.aae009==null){
						rs[i].data.aae009=response.data.kc33list[i][4].eac014;
					}
				}
		     }
		 	gridStore.add(rs);
		 	
		}
	}
	function clear(){
		odin.reset();
	}
	//查询待审核数据
	function query(){
		var dto={};
		 	dto.aae001=document.all.aae001.value;
		 	dto.aac003=document.all.aac003.value;
		 	dto.eac001=document.all.eac001.value;
		 	dto.aac001=document.all.aac001.value;
		 	dto.eke084=document.all.eke084.value;
		 	dto.lx=document.all.lx.value;
		 	dto.aae036bg=document.all.aae036bg.value.replace(/-/g,"");
		 	dto.aae036ed=document.all.aae036ed.value.replace(/-/g,"");
		 	dto.aae016=document.all.aae016.value.replace(/-/g,"");
		 	dto.eaz051=document.all.eaz051f.value;
		 	if(dto.eke084=='2'){
				var grid=Ext.getCmp("grid");
				grid.getColumnModel().setHidden(15,true);
				grid.getColumnModel().setHidden(16,true);
				grid.getColumnModel().setHidden(17,true);
				grid.getColumnModel().setHidden(18,true);
		 	}else{
		 		var grid=Ext.getCmp("grid");
				grid.getColumnModel().setHidden(15,false);
				grid.getColumnModel().setHidden(16,false);
				grid.getColumnModel().setHidden(17,false);
				grid.getColumnModel().setHidden(18,false);
		 	}
		getJzgzdqInfo(dto,getInfoSuccess,null);
	}
	function auditsave(){
		if(document.all.aae016.value=='1'){
			alert("已审核通过的数据无需再次审核");
			return false;
		}
		var dto={};
			dto.aae016="1";//审核通过
			dto.gridData=odin.getCheckGridToJsonData('grid');
//			alert('1');
//			var a= document.all.eaz051.value;
//			alert(a);
//			dto.eaz051=document.all.eaz051.value;
		audit(dto,auditsuccess,null);
	}
	function auditsuccess(response){
		alert("审核成功");
		odin.reset();
	}
	 
//	function doTime(obj){
//		var thisTime = obj.value.replace(/-/g,"");
//		alert(thisTime);
//		if(thisTime==""){
//			obj.value="";
//		}else{
//			obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
//		}	
//	}
//	
//	function doAae031(obj){
//		doTime(obj);
//		if(obj.value==""){
//			return false;
//		}
//		if(obj.value<document.all.aae030bg.value){
//			alert("开始时间不能大于结束时间！");
//			obj.value="";
//		}
//	}
//	
//	function doTab(obj){
//		if(window.event.keyCode == "0x09"){
//			doTime(obj);
//		}
//	}
	 
function startDate(obj){
	var start1=document.all.aae036bg.value;
	if(controlDate(obj,start1.length)==false){
    	document.all.aae036bg.value="";
   	}
	var start=document.all.aae036bg.value;
	var date=new Date();
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	if(start>sysdate){
		alert("不能大于当前日期!");
		document.all.aae036bg.value=sysdate;
		}
	var startDate=document.all.aae036bg.value; 		
}
function endDate(obj){
	var start1=document.all.aae036ed.value;
	if(controlDate(obj,start1.length)==false){
    	document.all.aae036ed.value="";
   	}
	var startTime=document.all.aae036bg.value;
	var end=document.all.aae036ed.value;
	var newdate=new Date();
	var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
	var d=newdate.getDate();d=(d <10?"0"+d:d);
	var systime=newdate.getFullYear()+"-"+m+"-"+d;
	if(end>systime){
		alert("不能大于当前日期!");
		document.all.aae036ed.value=systime;
		}
	if((end!="")&&(startTime>end)){
		alert("终止时间不能小于开始时间!");
		document.all.aae036ed.value="";
		}
	var endDate=document.all.aae036ed.value;
}	 

