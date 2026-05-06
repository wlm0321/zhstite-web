

/**
 * 查询
 */
 function getOrgInfo(response){
 //odin.formClear(document.clearForm); 
	 if(response.data.aaz001!=aaz001){
	  	 aaz001_old=aaz001;
		 document.all.aaz001.value=response.data.aaz001;
		 aaz001=response.data.aaz001
	 } 
	var aab001=response.data.aab001;
  	findOrgInfo(aab001,getInfoSuccess,null);
  //getOrgAccInfo(eab001,getOrgAccInfoSuccess,null);
}
//////////////////////智能获取单位信息/////////////////////////////////
function orgSearch(){
    var rs=OrgIntelligentSearch();
   	getOrgInfo(rs);
}
 

function query(){
	//var aae002=document.all.aae002.value;
	
	filterChange();
	var filter=document.all.filter.value;
	var filter_1=document.all.filter_1.value;
	//odin.alert(filter);
	selectquery(filter,filter_1,querySucc,null);	
}

//简易查询条件
function filterChange(){
	var aab301=document.all.aab301.value;
	var aab001=document.all.aab001.value;
	var aac003=document.all.aac003.value;
	var aae002=document.all.aae002.value;
	var aae135=document.all.aae135.value;
	var elc054=document.all.elc054.value;//是否第三方补差
	//var hkc010=document.all.hkc010.value;//家庭类别
	//var hkc012=document.all.hkc012.value;//低保类型
	//var hkc028=document.all.hkc028.value;//健康状况 
	//var jzlb=document.all.jzlb.value;//救助类别
	//var hkc009=document.all.hkc009.value;//申请类别
	//var hkc187=document.all.hkc187.value;//是否集中供养
	//var hkc015=document.all.hkc015.value;//困难类型
	var filter="";
	if(aab301!=null&&aab301!=""){
		filter=" and a.aab301='"+aab301+"'";
	}
	if(aac003!=null&&aac003!=""){
		filter=filter+" and a.aac003='"+aac003+"'";
	}
	if(aae002!=null&&aae002!=""){
		filter=filter+" and f.aae002='"+aae002+"'";
	}
	if(aae135!=null&&aae135!=""){
		filter=filter+" and a.aae135='"+aae135+"'";
	}
	if(aab001!=null&&aab001!=""){
		filter=filter+" and b.aab001='"+aab001+"'";
	}
	
	/*if(hkc010!=null&&hkc010!=""){
		filter=filter+" and hkc1.hkc010='"+hkc010+"'";
	}
	if(hkc012!=null&&hkc012!=""){
		filter=filter+" and hkc1.hkc012='"+hkc012+"'";
	}
	if(hkc028!=null&&hkc028!=""){
		filter=filter+" and exists(select 1 from hkc2 where hkc2.hkc001=hkc1.hkc001 and( hkc2.hkc305 is null or hkc2.hkc305!='0') and hkc028='"+hkc028+"') ";
	}
	if(jzlb!=null&&jzlb!=""){
		if(jzlb=="0"){//为低保
			filter=filter+" and hkc1.hkc009 in('1','2') ";
		}else if(jzlb=="1"){//为低收入
			filter=filter+" and hkc1.hkc009 in('3','4') ";
		}else{
			filter=filter+" and hkc1.hkc009 in('5','6') ";
		}
	}
	if(hkc009!=null&&hkc009!=""){
		filter=filter+" and hkc1.hkc009='"+hkc009+"'";
	}
	if(hkc015!=null&&hkc015!=""){
		filter=filter+" and hkc1.hkc015='"+hkc015+"'";
	}
	if(hkc187!=null&&hkc187!=""){
		if(hkc187=="0"){
			filter=filter+" and (hkc1.hkc187 is null or hkc1.hkc187='0')";
		}else{
			filter=filter+" and hkc1.hkc187='"+hkc187+"'";
		}
	}*/
	document.all.filter.value=filter;
	
	var elc007=document.all.elc007.value;
	var scbz=document.all.scbz.value;
	var ylbz=document.all.ylbz.value;
	var gwbz=document.all.gwbz.value;
	var zsf=document.all.zsf.value;
	var jdf=document.all.jdf.value;
	var filter_1="";
	if(elc054!=null&&elc054!=""){
		filter_1=filter_1+" and a.elc054='"+elc054+"'";
	}
	if(elc007!=null&&elc007!=""){
		filter_1=filter_1+" and a.elc007_1='"+elc007+"'";
	}
	if(scbz!=null&&scbz!=""){
		filter_1=filter_1+" and a.scbz='"+scbz+"'";
	}
	if(ylbz!=null&&ylbz!=""){
		filter_1=filter_1+" and a.ylbz='"+ylbz+"'";
	}
	if(gwbz!=null&&gwbz!=""){
		filter_1=filter_1+" and a.gwbz='"+gwbz+"'";
	}
	if(zsf!=null&&zsf!=""){
		filter_1=filter_1+" and a.zsf='"+zsf+"'";
	}
	if(jdf!=null&&jdf!=""){
		filter_1=filter_1+" and a.jdf='"+jdf+"'";
	}
	document.all.filter_1.value=filter_1;
	
}

function queryaac001(record){
	//document.all.aac001.value = record.aac001;
	//var aac001 = document.all.aac001.value;
	var aac001=record.aac001;
	document.all.aac001.value = aac001;
	//alert(3);
	takeac01(aac001,takeac01Succ,takeFail);
}

//获取低保核对申请未审核信息
function takeac01Succ(response){
	document.all.aac003.value=response.data.aac003;
	document.all.aae135.value=response.data.aae135;
	//odin.setSelectValue("aab301",response.data.aab301);
	odin.setSelectValue("aab301",response.data.aab301);
}

function takeFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}


//获取低保人员的家庭成员信息


function querySucc(response){
	   
           
	//赋值家庭成员信息
	var grid=Ext.getCmp("grid").store;
	var list=new Array(response.data.length);
	//alert(response.data.hkc2Data.length);
	for(var i=0;i<response.data.length;i++){
		list[i]=new Ext.data.Record({});
		list[i].data.aac003_1=response.data[i].aac003;
  		list[i].data.aae135_1=response.data[i].aae135;
  		list[i].data.aab001=response.data[i].aab001;
  		list[i].data.aab004=response.data[i].aab004;
  		//alert(response.data.hkc2Data[i]);
  		list[i].data.alc020_1=response.data[i].alc020;
  		list[i].data.scbz=response.data[i].scbz;
  		
  		//alert(response.data.hkc2Data[i].aac006);
  		list[i].data.elc007_1=response.data[i].elc007;
  		list[i].data.ylbz=response.data[i].ylbz;
  		list[i].data.gwbz=response.data[i].gwbz;
  		list[i].data.zsf=response.data[i].zsf;
  		list[i].data.jdf=response.data[i].jdf;
  		list[i].data.elc019_1=response.data[i].elc019;
  		list[i].data.elc054_1=response.data[i].elc054;
  		
  		/*if(response.data[i].aac001==document.all.aac001.value){//判断是否为申请人
  			list[i].data.hkc999=true;
  		}
  		if(response.data[i].hkc305!=null&&response.data[i].hkc305=="0"){
  			list[i].data.hkc305=true;
  		}
  		var hkc306=response.data[i].hkc306;
  		if(hkc306==null||hkc306==""||hkc306==" "){
  			list[i].data.hkc306=" ";
  			//alert("1");
  		}else{	
  			list[i].data.hkc306=response.data[i].hkc306;
  		}*/
	}
	grid.removeAll();
	grid.add(list);
	
}
   


