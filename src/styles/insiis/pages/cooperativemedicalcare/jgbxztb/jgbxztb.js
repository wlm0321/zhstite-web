function doSelect(record){
	//人员ID
	document.all.p_aac001.value = record.aac001;//获取本地人员编号
	var aae135=record.aae135;
	if(record.aac001!=""){ 
			getPersonReg(record.aac001,getPersonRegSuccess,null);
			jgbxx(aae135,jgbxxsucc,null);			 
	}  	
}

	
//////////////得到人员正在参保的险种//////////////
  	function getPersonRegSuccess(response){
  		
  		var addStore = Ext.getCmp('list').store;
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aaz159 = response.data[i].aaz159;
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.aaa027 = response.data[i].aaa027;
				addData[i].data.aae030_str=response.data[i].aae030;
				addData[i].data.aic001=response.data[i].aic001;
				addData[i].data.aac033_str=response.data[i].aac033;
				addData[i].data.eac070=response.data[i].eac070;
				addData[i].data.aac008=response.data[i].aac008;
				addData[i].data.aab050_str=response.data[i].aab050.toString();
				addData[i].data.aac001=response.data[i].aac001;
				addData[i].data.aaz001 = response.data[i].aaz001;
				addData[i].data.aac013 = response.data[i].aac013;
				addData[i].data.aab004 = response.data[i].aab004;
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.aab033 = response.data[i].aab033;	
				var ezd0011=response.data[i].ezd001;	
				if(ezd0011==''){
					addData[i].data.ezd001="00";
				}else{
					addData[i].data.ezd001 = ezd0011;
				}
				addData[i].data.aic020=response.data[i].aic020;
				addData[i].data.aac031=response.data[i].aac031;
				if(response.data[i].aac008="1"){
					if(response.data[i].aac031="1" ){
						addData[i].data.flag1="1";
					}else {
						addData[i].data.flag1="0";
					}
				}
			}
			addStore.removeAll();
			addStore.add(addData);
			
			
			
		}else{
			addStore.removeAll();
		}
  	}
	function jgbxxsucc(response){
		if(response.data.length>1){
			alert("该身份证对应多条信息");
			return;
		}
		
		document.all.s_aac001.value=response.data[0][0];
		document.all.aab069.value=response.data[0][1];
		document.all.aae180.value=response.data[0][2];
	}



function save(){
	odin.submit(JgbxztbForm,doSuccess,null)
}
function doSuccess(){
	alert("保存成功");
	odin.reset();
}
function clear(){
	odin.reset();
}

