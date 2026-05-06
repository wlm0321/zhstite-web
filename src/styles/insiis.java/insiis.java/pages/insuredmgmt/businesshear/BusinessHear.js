function getUnitsInsureInfo(record){
//	document.all.aaz001.value = record.aaz001;
	document.all.aaz001.value = record.data.aaz001;
}

function query(record){
	document.all.aac001.value = record.aac001;
	document.all.aac003.value = record.aac003;
	document.all.aae135.value = record.aae135;
	document.all.eac001.value = record.eac001;
}

function change(){
	var slywxm = document.all.slywxm.value;
	if(slywxm == '0'){
		document.all.tjcl.value = '身份证复印件、缴费凭证等资料复印件';
	}else if(slywxm == '1'){
		document.all.tjcl.value = '单位调整基数的相关说明及资料';
	}else if(slywxm == '2'){
		document.all.tjcl.value = '身份证复印件、原单位或原单位清算组盖章的企业中断（终止）养老保险关系人员缴费年限审定表';
	}else if(slywxm == '3'){
		document.all.tjcl.value = '单位申报的原始材料或要求提供的其它材料及其复印件';
	}else if(slywxm == '4'){
		document.all.tjcl.value = '身份证复印件、未参保集体企业人员提供户籍证明、曾经在浙江省企业内工作过的证明、离开单位人员、复退军人、知青提供市人社局养老处审批表、有城乡居报的人员提供居报卡、发票';
	}else if(slywxm == '5'){
		document.all.tjcl.value = '转出地社保机构开具的《缴费凭证》';
	}else if(slywxm == '6'){
		document.all.tjcl.value = '《嘉兴市用人单位参加社会保险人员减少明细表》、嘉兴市本级人社部门退休审批材料、养老手册、缴费凭证等';
	}
}

function save(){
	var aac001 = document.all.aac001.value;
	var aaz001 = document.all.aaz001.value;
	var slywxm = document.all.slywxm.value;
	
//	alert(document.all.aaz001.value);
	var tjcl = document.all.tjcl.value;
	if(aac001 == null || aac001 == ''){
		alert("请输入人员");
		return false;
	}
//	alert(aaz001);
	if(aaz001 == null || aaz001 == ''){
		alert("请输入单位");
		return false;
	}
	if(slywxm == null || slywxm == ''){
		alert("请输入受理业务项目");
		return false;
	}
	if(tjcl == null || tjcl == ''){
		alert("请输入提交材料");
		return false;
	}
	
	odin.submit(document.businesshearForm, saveSucc, null);

}
function saveSucc(response){
	var aaz002 = response.data;
	alert("保存成功");
//	odin.alert(aaz002);
	odin.billPrint("JX01019095",""," aaz002 "+aaz002,true);
	odin.billPrint("JX01019096",""," aaz002 "+aaz002,true);
//	odin.billPrint("YW01010034",""," aaz001 "+aaz001,false);
	odin.reset();
}

