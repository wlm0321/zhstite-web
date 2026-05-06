//获取单位退休人员信息///////////////
	function getOrgInfo(response){
		var aaz001=response.data.aaz001;
		if(aaz001!=""){
	        var sql="select c.eac001,c.aac001,c.aac003,c.aae135,b.aae140 from ac02 a,ic10 b,ac01 c "
	        +" where a.aae140='20' and a.eac070='2' and a.aac008='1' "
	        +" and a.aac001=b.aac001 and b.aae140 in ('10','11','20') and a.aac001=c.aac001 and ((b.aae140 in ('10','11') "
	        +" and exists (select 1 from ac60 where aac001=a.aac001 and eae003 in ('10','11') and aaz001="+aaz001+")) "
	        +" or (b.aae140='20' and b.aae199="+aaz001+")) order by c.aac003 desc";
	        var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid', params);
		}
	}
//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	   	getOrgInf(rs);
	}
	////查询人员信息/////////
	function getPersonInfo(response){
	    var aac001 = response.aac001;
	    findPersonInfo(aac001,findPersonInfoSucc,null);
	    getPerOrgInfo(aac001,getPerOrgInfoSucc,null);
	}
	function findPersonInfoSucc(response){
	    var ab02Store=Ext.getCmp("grid").store;
        var ab02Data=new Array(response.data.length);
	    for(var i=0;i<response.data.length;i++){
			ab02Data[i]=new Ext.data.Record({});
			ab02Data[i].data.check=true;
			ab02Data[i].data.aac001=response.data[i].aac001;
			ab02Data[i].data.aac003=response.data[i].aac003;
			ab02Data[i].data.eac001=response.data[i].eac001;
			ab02Data[i].data.aae135=response.data[i].aae135;
			ab02Data[i].data.aae140='20';
		} 	
		ab02Store.removeAll();
		ab02Store.add(ab02Data);
	}
	function getPerOrgInfoSucc(response){
	   document.all.eab001.value=response.data.eab001;
	   document.all.aaz001.value=response.data.aaz001;
	   document.all.aae044.value=response.data.aae044;
	}
	//设置起止年月
	function setDate(){
		var aae041 = document.all.begin.value;
		var aae042 = document.all.end.value;
		if(aae041 == null){
			aae041 = "";
		}
		if(aae042 == null){
			aae042 = "";
		}
		var grid = Ext.getCmp('grid');
		for (var j = 0; j < grid.store.getCount(); j++) {
			grid.store.getAt(j).set('aae041', aae041);
			grid.store.getAt(j).set('aae042', aae042);
		}
	}
      /////////////修改缴费基数///////
      function changeAae180(){
            var aae180 = document.all.aae180new.value;
	        var grid = Ext.getCmp('grid');
			for (var j = 0; j < grid.store.getCount(); j++) {
			grid.store.getAt(j).set('aae180', aae180);
		}
      }
   function save(){
     if(document.all.checked.checked){
        document.all.flag.value=1;
     }else{
        document.all.flag.value=0;
     }
		odin.getGridJsonData("grid");	    
	    odin.submit(document.medRetireAccountForm,saveSuccess,null);
    }
    function saveSuccess(response){
  		odin.alert('保存成功',dother); 				
    }
    function dother(){
      odin.reset();
    }
   	function doAddAll(){
	var grid = Ext.getCmp('grid');
	for(var j=0;j<grid.store.getCount();j++){
		grid.store.getAt(j).set('check',true);
	}
}

    function doRemoveAll(){
	var grid = Ext.getCmp('grid');
	for (var j = 0; j < grid.store.getCount(); j++) {
		grid.store.getAt(j).set('check', false);
	}
} 
    
    function query(){}
   function clear(){
    odin.reset();
    }
   function compute(){}

