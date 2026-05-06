	//查询参保信息
	function Search(){
		var aae001 = document.all.aae001.value;
		var eaz088 = document.all.eaz088.value;
		var aae135 = document.all.aae135.value;
		if(eaz088 != "" || aae135 != ""){
			if(aae135 != ""){		//根据身份证获取参保信息
				getInsInfoByAae135(aae001,aae135,getSucc,null)
			}
			if(eaz088 != "")		//根据户号获取参保信息
				getRuralMedInsureInfo(eaz088,aae001,getSucc,null);
		}	
		else
			alert("户号或身份证号不能为空！");
	}
	
	
	function getSucc(response){
		var eab009 = document.all.eab009.value;
		var town_flag = document.all.town_flag.value;
		var remark = "";
		var tsry = "";
		var ruralmedlistStore = Ext.getCmp("ruralmedlist").store;
		var ruralmedlistData = new Array(response.data.length);
		for(var i=0; i<response.data.length; i++){
			ruralmedlistData[i] = new Ext.data.Record({});
			
			if(MDParam.param1 == "Town" && town_flag == "1" && eab009 != response.data[i].eab009){
				alert("人员不在您所管辖范围，您无权进行操作！");
				odin.reset();
				return false;
			}
			ruralmedlistData[i].data.eaz089 = response.data[i].eaz089;
			ruralmedlistData[i].data.aae001 = response.data[i].aae001;
			ruralmedlistData[i].data.eaz088 = response.data[i].eaz088;
			ruralmedlistData[i].data.aaa156 = response.data[i].aaa156;
			ruralmedlistData[i].data.eaz079 = response.data[i].eaz079;
			ruralmedlistData[i].data.aac003 = response.data[i].aac003;
			ruralmedlistData[i].data.aac004 = response.data[i].aac004;
			ruralmedlistData[i].data.aae135 = response.data[i].aae135;
			ruralmedlistData[i].data.eac093 = response.data[i].eac093;	//参加城保标志
			ruralmedlistData[i].data.eaz090_old = response.data[i].eaz090;
			ruralmedlistData[i].data.eaz090 = response.data[i].eaz090;
			if(response.data[i].eac099 == "null"){
				ruralmedlistData[i].data.eac099 = "";
			}
			else{
				ruralmedlistData[i].data.eac099 = response.data[i].eac099;
			}
		    if(response.data[i].eac093 == "1"){
		    	tsry = "1";
				remark = remark + "|城";
			}
			if(response.data[i].eac094 == "1"){
				tsry = "1";
				remark = remark + "|失";
			}
			if(response.data[i].eac048 != "0"){
				tsry = "1";
				remark = remark + "|低";
			}
			if(response.data[i].eac095 == "1"){
				tsry = "1";
				remark = remark + "|独";
			}
			if(response.data[i].eac096 == "1"){
				tsry = "1";
				remark = remark + "|军";
			}
			if(response.data[i].eac097 == "1"){
				tsry = "2";
				remark = remark + "|教";
			}
			if(response.data[i].eac098 == "1"){
				tsry = "2";
				remark = remark + "|模";
			}
			ruralmedlistData[i].data.remark = remark;		//备注
			ruralmedlistData[i].data.tsry = tsry;		//特殊人员
			remark = "";
			tsry = "";
		}
		ruralmedlistStore.removeAll();
	  	ruralmedlistStore.add(ruralmedlistData);
	}
	
	//保存参保信息
	function save(){
		
		odin.ext.getCmp('ruralmedlist').stopEditing();
		var ruralmeddata = Ext.getCmp('ruralmedlist').store.data;
		var eaz090_0 = 0;	//不参保
		var eaz090_25 = 0;	//小额
		var eaz090_26 = 0;	//大额
		var tsry_0 = 0;	//特殊人员不参保
		var tsry_25 = 0;	//特殊人员小额
		var tsry_26 = 0;	//特殊人员大额
		for(var i = 0; i < ruralmeddata.length; i++){
			if(ruralmeddata.itemAt(i).get('eaz090') == null || ruralmeddata.itemAt(i).get('eaz090') == ""){
				alert(ruralmeddata.itemAt(i).get('aac003')+"该人员未选择参保类型");
				return false;
			}
			if(ruralmeddata.itemAt(i).get('eac093') == "1" && (ruralmeddata.itemAt(i).get('eaz090') == "25" || ruralmeddata.itemAt(i).get('eaz090') == "26")){
				alert("第" + (i+1) + "行:" + ruralmeddata.itemAt(i).get('aac003')+"城医人员不允许参保!");
				return false;
			}
			if(ruralmeddata.itemAt(i).get('eaz090') != null && ruralmeddata.itemAt(i).get('eaz090') != "" 
				&& ruralmeddata.itemAt(i).get('eaz090') != "0" && ruralmeddata.itemAt(i).get('eac099') != null
				&& ruralmeddata.itemAt(i).get('eac099') != ""){
				alert("第" + (i+1) + "行:" + ruralmeddata.itemAt(i).get('aac003')+"该人员参保大小额不应该又选择不参保原因！");
				return false;
			}
			//if(ruralmeddata.itemAt(i).get('remark') != null && ruralmeddata.itemAt(i).get('remark') != ""){
			//	continue;	//特殊人员可以不做控制
			//}
			if(ruralmeddata.itemAt(i).get('eaz079') == "3" || ruralmeddata.itemAt(i).get('eaz079') == "4"){
				continue;	//集体户不控制
			}
			if(ruralmeddata.itemAt(i).get('eac093') == "1"){
				continue;	//城医可以不做控制
			}
			if(ruralmeddata.itemAt(i).get('tsry') == "2"){	//劳模,教师不做控制
				continue;
			}
			if(ruralmeddata.itemAt(i).get('tsry') == "1"){	//特殊人员
				if(ruralmeddata.itemAt(i).get('eaz090') == "0"){
					if(ruralmeddata.itemAt(i).get('eac099') == null || ruralmeddata.itemAt(i).get('eac099') == ""){
						tsry_0 = 1;
					}
				}
				else if(ruralmeddata.itemAt(i).get('eaz090') == "25"){
					tsry_25 = 1;
				}
				else{
					tsry_26 = 1;
				}
			}
			else{ 
				if(ruralmeddata.itemAt(i).get('eaz090') == "0"){
					if(ruralmeddata.itemAt(i).get('eac099') == null || ruralmeddata.itemAt(i).get('eac099') == ""){
							eaz090_0 = 1;
					}
					//eaz090_0 = 1;
					//if(ruralmeddata.itemAt(i).get('eac099') == "1"){
					//	if(ruralmeddata.itemAt(i).get('eac093') != "1"){	//如果选择的是城保已参加需校验是否属实
					//		alert(ruralmeddata.itemAt(i).get('aac003') + "未参加城保");	
					//		return false;
					//	}
					//}
				}
				else if(ruralmeddata.itemAt(i).get('eaz090') == "25"){
					eaz090_25 = 1;
				}
				else{
					eaz090_26 = 1;
				}
			}
		}
		if((eaz090_0 + eaz090_25 + eaz090_26) > 1){		//进行校验
			alert("人员参保不一致");
			return false;
		}
		if((tsry_0 + tsry_25 + tsry_26) > 1){
			alert("特殊人员参保不一致");
			return false;
		}
		if((eaz090_25 != 0 || eaz090_26 != 0) && (tsry_25 != 0 || tsry_26 != 0)){	
			//同一户普通人员参保,特殊人员也参保,参保类型要一致
			if(eaz090_25 != tsry_25 || eaz090_26 != tsry_26){
				alert("特殊人员和普通人员大小额参保不一致");
				return false;
			}
		}
		odin.getGridJsonData("ruralmedlist");
		odin.submit(document.rminsurealterForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功！");
		odin.reset();
	}
	
	function clear(){}
	function compute(){}
	function query(){
		Search();
	}
	
	//参保类型变动赋值
	function setEaz090(){
		var eaz090;
		for(var i=0;i<document.all.eaz090.length;i++){
			if(document.all.eaz090[i].checked){
				eaz090 = document.all.eaz090[i].value;
			}
		}
		var ruralmedlistStore = Ext.getCmp("ruralmedlist").store;
		var rows = Ext.getCmp("ruralmedlist").store.getCount();
		for(var i=0; i < rows; i++){
			ruralmedlistStore.getAt(i).set('eaz090', eaz090);
		}
	}


