	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;
		loadBasicInfo(aac001,loadBasicInfoSucc,null);	
	}
	
	function loadBasicInfoSucc(response){
		document.all.aaz289_old.value = response.data.aaz289;
		document.all.aae041.value = response.data.aae041;
		document.all.eac070.value = response.data.eac070;
		if(response.data.eac070 == "2"){
			document.all.eaa007.value = response.data.eaa007;
			var benefitListStore=Ext.getCmp("grid1").store;
    		var rs=new Array(response.data.grid.length);
  			for(i=0;i<response.data.grid.length;i++){
    			rs[i] = new Ext.data.Record(response.data.grid[i]);
    		}
			benefitListStore.removeAll();
  			benefitListStore.add(rs);
  			document.getElementById("aaaa").style.display="";
		}
		else{
			document.getElementById("aaaa").style.display="none";
		}
		//document.all.aaz001.value = response.data.aaz001;
		document.all.aaz159.value = response.data.aaz159;
		document.all.eac061.value = response.data.eac061;
	}
	
	function clear(){
		odin.reset();
	}
	function save(){
		var aaz001 = document.all.aaz001.value;
		if(aaz001 == null || aaz001 == ""){
			alert("请输入变更后的单位!");
		}
		odin.submit(document.landtranstosuburbiaForm, saveSucc, null);
	}
	
	function saveSucc(response){
		alert("变动成功!");
		odin.reset();
	}
	function compute(){
		var aac001 = document.all.aac001.value;
		var aaz159 = document.all.aaz159.value;
		var eac070 = document.all.eac070.value;
		var eac061 = document.all.eac061.value;
		calculateBenefit(aac001,aaz159,eac070,Date.addMonthYM(eac061,-1), computeSucc, null);
	}
	
	function computeSucc(response){
		document.all.aae019.value = response.data.aae019;
		document.all.aae239.value = response.data.aae239;
		document.all.eac046.value = response.data.eac046;
		if(document.all.eac070.value == "2"){
			var benefitListStore = Ext.getCmp("grid2").store;
    		var rs=new Array(response.data.grid.length);
  			for(i=0;i<response.data.grid.length;i++){
  				rs[i] = new Ext.data.Record(response.data.grid[i]);
    		}
			benefitListStore.removeAll();
  			benefitListStore.add(rs);
  			document.all.ezz001.value = response.data.ezz001;
  			document.all.ezz002.value = response.data.ezz002;
		}
	}
	
	function query(){}
	
	function orgSearch(){
		var rs=OrgIntelligentSearch();
    	if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     		alert("无此单位");
    	}
	}
	

