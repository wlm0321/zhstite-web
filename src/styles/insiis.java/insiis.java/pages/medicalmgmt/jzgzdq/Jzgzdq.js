	
	
	//保存
	function save(){
		if(document.all.aac001.value != null && document.all.aac001.value != ""){
			document.all.aae016.value="";
			odin.submit(document.all.jzgzdqForm,savesuccess,null);
		}
		else{
			alert("请选择人员");
		}
	}
	function savesuccess(){
		alert("保存成功");
		odin.reset();
	}
	//查询
	function checkRetrieAdminAudit (response){
		document.all.aac001.value=response.aac001;
		document.all.eac001.value=response.eac001;
		document.all.aae135.value=response.aae135;
		document.all.aac003.value=response.aac003;
	 	var aac001=response.aac001;
	 	var aae016=document.all.aae016.value;
		getJzgzdqInfo(aac001,aae016,getInfoSuccess,null);
	}
	function getInfoSuccess(response){
		if (response.data.ac40list.length>0) {
			var aae016=document.all.aae016.value;
			if(aae016==""||aae016==null){
				document.all.aaz401.value=response.data.ac40list[0][0].aaz401;
				odin.setSelectValue("aab302",response.data.ac40list[0][0].aab302);
				odin.setSelectValue("eac175",response.data.ac40list[0][0].eac175);
				odin.setSelectValue("eac176",response.data.ac40list[0][0].eac176);
				document.all.aae006.value=response.data.ac40list[0][0].aae006;
				document.all.aae013.value=response.data.ac40list[0][0].aae013;
			}
			else{
				var gridStore=Ext.getCmp("grid").store;
				var rs=new Array(response.data.ac40list.length);
				for(i=0;i<response.data.ac40list.length;i++){
					rs[i]=new Ext.data.Record({});
					rs[i].data.aaz401=response.data.ac40list[i][0].aaz401;
					rs[i].data.aac003=response.data.ac40list[i][1].aac003;
					rs[i].data.eac001=response.data.ac40list[i][1].eac001;
					rs[i].data.aae135=response.data.ac40list[i][1].aae135;
					rs[i].data.aab302=response.data.ac40list[i][0].aab302;
					rs[i].data.eac175=response.data.ac40list[i][0].eac175;
					rs[i].data.eac176=response.data.ac40list[i][0].eac176;
					rs[i].data.aae036=odin.Ajax.formatDate(response.data.ac40list[i][0].aae036);
					rs[i].data.aae011=response.data.ac40list[i][2].operatorname;
					rs[i].data.aae006=response.data.ac40list[i][0].aae006;
					rs[i].data.aae013=response.data.ac40list[i][0].aae013;
			     }
				gridStore.removeAll();
			 	gridStore.add(rs);
			}
		}
	}
	function clear(){
		odin.reset();
	}
	//查询待审核数据
	function query(){
	 	var aac001=0;
	 	var aae016=document.all.aae016.value;
		getJzgzdqInfo(aac001,aae016,getInfoSuccess,null);
	}
	function auditsave(){
		var dto={};
			dto.aae016="1";//审核通过
			dto.gridData=odin.getCheckGridToJsonData('grid');
		audit(dto,auditsuccess,null);
	}
	function auditsuccess(response){
		alert("审核成功");
		odin.reset();
	}
	 
	 
	 
	 

