var documpute = false;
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
function orgSearch(){
	var rs=OrgIntelligentSearch();
	var gridStore = Ext.getCmp('grid').store;
	gridStore.removeAll();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
    }
}

function clear(){
	odin.reset();
}
	
function query(){
	var aaz001 = document.all.aaz001.value;
	getPersonnelInsuranceInfo(aaz001,querySucc,null,true,true)
}

function querySucc(response){
	var aac001 = 0;
	var count = 0;
	var gridStore = Ext.getCmp('grid').store;
	var eac084 = document.all.eac084.value;
	for (var i = 0; i < response.data.length; i++){
		if(aac001 != response.data[i].aac001){
			aac001 = response.data[i].aac001;
			count = count + 1;
		}
	}
	aac001 = 0;
	var gridData = new Array(count);
	for(var i = -1, j = 0; j < response.data.length; j++){
		//alert(response.data[j].aac001);
		if(aac001 != response.data[j].aac001){
			aac001 = response.data[j].aac001;
			i = i + 1;
			gridData[i] = new Ext.data.Record({});
			gridData[i].data.check = false;
			gridData[i].data.old = false;
			gridData[i].data.old11 = false;
			gridData[i].data.med = false;
			gridData[i].data.med22 = false;
			gridData[i].data.med23 = false;
			gridData[i].data.idle = false;
			gridData[i].data.bear = false;
			gridData[i].data.injure = false;
			gridData[i].data.oldorg = 0;
			gridData[i].data.oldper = 0;
			gridData[i].data.medorg = 0;
			gridData[i].data.medper = 0;
			gridData[i].data.med22org = 0;
			gridData[i].data.med22per = 0;
			gridData[i].data.med23org = 0;
			gridData[i].data.med23per = 0;
			gridData[i].data.idleorg = 0;
			gridData[i].data.idleper = 0;
			gridData[i].data.bearorg = 0;
			gridData[i].data.injureorg = 0;
			gridData[i].data.aac001 = response.data[j].aac001;
			gridData[i].data.eac001 = response.data[j].eac001;
			gridData[i].data.aac003 = response.data[j].aac003;
			//gridData[i].data.aae180 = response.data[j].aae180;
			if(eac084 == null || eac084 == ""){
				gridData[i].data.eac084 = "";
			}
			else{
				gridData[i].data.eac084 = eac084;
			}
			if(aac001 == response.data[j].aac001){
				if(response.data[j].aae140 == "10"){
					gridData[i].data.old = true;
					gridData[i].data.oldaaz157 = response.data[j].aaz157;
				}
				else if(response.data[j].aae140 == "11"){
					gridData[i].data.old11 = true;
					gridData[i].data.old11aaz157 = response.data[j].aaz157;
				}
				else if(response.data[j].aae140 == "20"){
					gridData[i].data.med = true;
					gridData[i].data.medaaz157 = response.data[j].aaz157;
				}
				else if(response.data[j].aae140 == "22"){
					
					gridData[i].data.med22 = true;
					gridData[i].data.med22aaz157 = response.data[j].aaz157;
				}
				else if(response.data[j].aae140 == "23"){
					gridData[i].data.med23 = true;
					gridData[i].data.med23aaz157 = response.data[j].aaz157;
				}
				else if(response.data[j].aae140 == "30"){
					gridData[i].data.injure = true;
					gridData[i].data.injureaaz157 = response.data[j].aaz157;
				}
				else if(response.data[j].aae140 == "40"){
					gridData[i].data.bear = true;
					gridData[i].data.bearaaz157 = response.data[j].aaz157;
				}
				else if(response.data[j].aae140 == "50"){
					gridData[i].data.idle = true;
					gridData[i].data.idleaaz157 = response.data[j].aaz157;
				}
				else{}
			}
		}
		else{
			if(response.data[j].aae140 == "10"){
				gridData[i].data.old = true;
				gridData[i].data.oldaaz157 = response.data[j].aaz157;
			}
			else if(response.data[j].aae140 == "11"){
				gridData[i].data.old11 = true;
				gridData[i].data.old11aaz157 = response.data[j].aaz157;
			}
			else if(response.data[j].aae140 == "20"){
				gridData[i].data.med = true;
				gridData[i].data.medaaz157 = response.data[j].aaz157;
			}
			else if(response.data[j].aae140 == "22"){	
				gridData[i].data.med22 = true;
				gridData[i].data.med22aaz157 = response.data[j].aaz157;
			}
			else if(response.data[j].aae140 == "23"){
				gridData[i].data.med23 = true;
				gridData[i].data.med23aaz157 = response.data[j].aaz157;
			}
			else if(response.data[j].aae140 == "30"){
				gridData[i].data.injure = true;
				gridData[i].data.injureaaz157 = response.data[j].aaz157;
			}
			else if(response.data[j].aae140 == "40"){
				gridData[i].data.bear = true;
				gridData[i].data.bearaaz157 = response.data[j].aaz157;
			}
			else if(response.data[j].aae140 == "50"){
				gridData[i].data.idle = true;
				gridData[i].data.idleaaz157 = response.data[j].aaz157;
			}
			else{}
		}
		
	}
	gridStore.removeAll();
  	gridStore.add(gridData);
}

function compute(){
	caleaz084();
	var aaz001 = document.all.aaz001.value;
	var grid = odin.getGridJsonData("grid");
	var begin = document.all.begin.value;
	var end = document.all.end.value;
	var aab033= document.all.aab033.value;
	if(aaz001 == null || aaz001 == ""){
		alert("请输入单位");
		return;
	}
	if(begin == null || begin == ""){
		alert("请输入开始时间");
		return;
	}
	if(end == null || end == ""){
		//alert("请输入结束时间");
		//return;
		end = begin;
	}
	if(aab033 == null || aab033 == ""){
		alert("请输入征收方式");
		return;
	}
	calculate(aaz001,grid,begin,end,aab033,calSucc,null,true,true);
}

function calSucc(response){
	var gridStore = Ext.getCmp('grid').store;
//	alert("response");
//	alert(response.data);
//	alert(response.data.length);
	for (var j = 0; j < gridStore.getCount(); j++) {
		gridStore.getAt(j).set('oldorg', 0);
		gridStore.getAt(j).set('oldper', 0);
		gridStore.getAt(j).set('medorg', 0);
		gridStore.getAt(j).set('medper', 0);
		gridStore.getAt(j).set('idleorg', 0);
		gridStore.getAt(j).set('bearorg', 0);
		gridStore.getAt(j).set('injureorg', 0);
	}
	for (var i = 0; i < response.data.length; i++) {
		for (var j = 0; j < gridStore.getCount(); j++) {
			if(gridStore.getAt(j).get('aac001') == response.data[i].aac001){
				//alert(gridStore.getAt(j).get('aac003')+":"+response.data[i].aae140+":"+response.data[i].aae020)
				//alert((response.data[i].aae140 == "10"));
				if(response.data[i].aae140 == "10" || response.data[i].aae140 == "11"){
					gridStore.getAt(j).set('oldorg', gridStore.getAt(j).get('oldorg')+response.data[i].aae020);
					gridStore.getAt(j).set('oldper', gridStore.getAt(j).get('oldper')+response.data[i].aae022);
				}
				else if(response.data[i].aae140 == "20"){
					gridStore.getAt(j).set('medorg', gridStore.getAt(j).get('medorg')+response.data[i].aae020);
					gridStore.getAt(j).set('medper', gridStore.getAt(j).get('medper')+response.data[i].aae022);
				}
				else if(response.data[i].aae140 == "22"){
					gridStore.getAt(j).set('med22org', gridStore.getAt(j).get('med22org')+response.data[i].aae020);
					gridStore.getAt(j).set('med22per', gridStore.getAt(j).get('med22per')+response.data[i].aae022);
				}
				else if(response.data[i].aae140 == "23"){
					gridStore.getAt(j).set('med23org', gridStore.getAt(j).get('med23org')+response.data[i].aae020);
					gridStore.getAt(j).set('med23per', gridStore.getAt(j).get('med23per')+response.data[i].aae022);
				}
				else if(response.data[i].aae140 == "50"){
					gridStore.getAt(j).set('idleorg', gridStore.getAt(j).get('idleorg')+response.data[i].aae020);
					gridStore.getAt(j).set('idleper', gridStore.getAt(j).get('idleper')+response.data[i].aae022);
				}
				else if(response.data[i].aae140 == "40"){
					gridStore.getAt(j).set('bearorg', gridStore.getAt(j).get('bearorg')+response.data[i].aae020);
				}
				else if(response.data[i].aae140 == "30"){
					gridStore.getAt(j).set('injureorg', gridStore.getAt(j).get('injureorg')+response.data[i].aae020);
				}
				break;
			}
		}
	}
	documpute = true;
}
	
function save(){
	caleaz084();
	if (document.all.checked.checked) {
		document.all.eae013.value=true;
	}else{
		document.all.eae013.value=false;
	}
	var begin = document.all.begin.value;
	var end = document.all.end.value;
	if(end == null || end == ""){
		document.all.end.value = begin;
	}
	if(documpute != true){
		alert("请先计算后,再保存!");
		return false;
	}
	odin.getGridJsonData("grid");
	odin.submit(document.orgcontrbaseadjapplyForm,saveSucc,null);
}

function saveSucc(){
	alert("保存成功！");
	odin.reset();
}

function setEac084(){
	var eac084 = document.all.eac084.value;
	var gridStore = Ext.getCmp('grid').store;
	for (var j = 0; j < gridStore.getCount(); j++) {
		gridStore.getAt(j).set('eac084', eac084);
	}
}

function caleaz084(){
	var eac084;
	var gridStore = Ext.getCmp('grid').store;
	for (var j = 0; j < gridStore.getCount(); j++) {
		eac084 = gridStore.getAt(j).get('eac084');
		eac084 = eac084 + " ";
		//alert(eac084.substring(0,4));
		eac084 = eac084.substring(0,4);
		//alert(eac084.substring(3,4));
		if(parseInt(eac084.substring(3, 4)) <= 5 && parseInt(eac084.substring(3, 4)) >= 1){
			eac084 = parseInt(eac084.substring(0, 3))*10 + 5;
		}
		else if(parseInt(eac084.substring(3, 4)) <= 9 && parseInt(eac084.substring(3, 4)) >= 6){
			eac084 = (parseInt(eac084.substring(0, 3))+1)*10;
		}
		
		gridStore.getAt(j).set('eac084', Math.round(eac084));
	}
}


