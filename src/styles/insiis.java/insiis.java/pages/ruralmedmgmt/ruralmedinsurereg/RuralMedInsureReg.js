	//查询相关镇、村、街路巷的人员基本信息
	function Search(){
		var eaz076 = document.all.eaz076.value;
		var eaz077 = document.all.eaz077.value;
		var aae001 = document.all.aae001.value;
		if(aae001 == null || aae001 == ""){
			aae001 = 0;
		}
		getBasicInfo(eaz076, eaz077, aae001, searchSucc, null);
	}
	
	function searchSucc(response){
		var eaz090 = "0";
		var eac099 = "";
		var remark = "";
		var tsry = "";
		var eaz088 = "0";
		for(var i=0;i<document.all.eaz090.length;i++){
			if(document.all.eaz090[i].checked){
				eaz090 = document.all.eaz090[i].value;
			}
		}
		var ruralmedlistStore = Ext.getCmp("ruralmedlist").store;
		var ruralmedlistData = new Array(response.data.length);
		for(var i=0; i<response.data.length; i++){
			eaz090 = "";
			eac099 = "";
			remark = "";
			tsry = "";
			
			ruralmedlistData[i] = new Ext.data.Record({});
			ruralmedlistData[i].data.eaz089 = response.data[i].eaz089;
			if(eaz088 != response.data[i].eaz088){					//户号如果与前面的相同就不再显示
				eaz088 = response.data[i].eaz088;
				//alert(eaz088);
				ruralmedlistData[i].data.eaz088 = eaz088;
			}
			else{
				ruralmedlistData[i].data.eaz088 = "";
			}
			//ruralmedlistData[i].data.eaz088 = response.data[i].eaz088;
			ruralmedlistData[i].data.eaz079 = response.data[i].eaz079;	//户别
			ruralmedlistData[i].data.aaa156 = response.data[i].aaa156;	//与户主关系
			ruralmedlistData[i].data.aac003 = response.data[i].aac003;	//姓名
			ruralmedlistData[i].data.aac004 = response.data[i].aac004;	//性别
			ruralmedlistData[i].data.aae135 = response.data[i].aae135;	//身份证
			ruralmedlistData[i].data.eac093 = response.data[i].eac093;	//参加城保标志
			//ruralmedlistData[i].data.eaz090 = eaz090;
			//ruralmedlistData[i].data.eac099 = null;
			if(response.data[i].eac093 == "1"){
				remark = remark + "|城";
				eaz090 = "0";						//城保已参加默认不参保,不参保原因为城保已参加
				eac099 = "1";
			}
			if(response.data[i].eac094 == "1"){
				remark = remark + "|失";				//失地养老默认参加小额
				tsry = "1";	//特殊人员标志
				if(response.data[i].eac093 == "0"){
					eaz090 = "25";						
				}
			}
			if(response.data[i].eac048 != "0"){
				remark = remark + "|低";				//低保默认参加小额
				tsry = "1";	//特殊人员标志
				if(response.data[i].eac093 == "0"){
					eaz090 = "25";						
				}
			}
			if(response.data[i].eac095 == "1"){
				remark = remark + "|独";				//独生子女默认参加小额
				tsry = "1";	//特殊人员标志
				if(response.data[i].eac093 == "0"){
					eaz090 = "25";						
				}
			}
			if(response.data[i].eac096 == "1"){
				remark = remark + "|军";				//在乡复员默认参加小额
				tsry = "1";	//特殊人员标志
				if(response.data[i].eac093 == "0"){
					eaz090 = "25";						
				}
			}
			if(response.data[i].eac097 == "1"){
				remark = remark + "|教";				//退休民办教师默认参加大额
				tsry = "2";	//特殊人员标志
				if(response.data[i].eac093 == "0"){
					eaz090 = "26";						
				}
			}
			if(response.data[i].eac098 == "1"){
				remark = remark + "|模";				//农村劳模默认参加大额
				tsry = "2";	//特殊人员标志
				if(response.data[i].eac093 == "0"){
					eaz090 = "26";						
				}
			}
			if(eaz090 != "0"){
				eac099 = "";
			}
			ruralmedlistData[i].data.eaz090 = eaz090;		//参保类型
			ruralmedlistData[i].data.eac099 = eac099;		//不参保原因
			ruralmedlistData[i].data.remark = remark;		//备注
			ruralmedlistData[i].data.tsry = tsry;		//特殊人员标志
		}
		ruralmedlistStore.removeAll();
	  	ruralmedlistStore.add(ruralmedlistData);
	}
	
	function check(){
		//alert("check");
		odin.ext.getCmp('ruralmedlist').stopEditing();
		var ruralmeddata = Ext.getCmp('ruralmedlist').store.data;
		var eaz088 = 0;	//户号
		var eaz090_0 = 0;	//不参保
		var eaz090_25 = 0;	//小额
		var eaz090_26 = 0;	//大额
		var tsry_0 = 0;	//特殊人员不参保
		var tsry_25 = 0;	//特殊人员小额
		var tsry_26 = 0;	//特殊人员大额
		for(var i = 0; i < ruralmeddata.length; i++){
			//alert(ruralmeddata.itemAt(i).get('eaz090') + "--" + ruralmeddata.itemAt(i).get('eac099'));
			if(ruralmeddata.itemAt(i).get('eaz090') == null || ruralmeddata.itemAt(i).get('eaz090') == ""){
				alert("第" + (i+1) + "行:" + ruralmeddata.itemAt(i).get('aac003')+"该人员未选择参保类型");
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
			if(ruralmeddata.itemAt(i).get('eaz079') == "3" || ruralmeddata.itemAt(i).get('eaz079') == "4"){
				//alert(ruralmeddata.itemAt(i).get('eaz079'));
				if(ruralmeddata.itemAt(i).get('eaz088') != null && ruralmeddata.itemAt(i).get('eaz088') != "" && ruralmeddata.itemAt(i).get('eaz088') != eaz088){
					eaz088 = ruralmeddata.itemAt(i).get('eaz088');
					eaz090_0 = 0;	//重新置0
					eaz090_25 = 0;
					eaz090_26 = 0;
					tsry_0 = 0;	//重新置0
					tsry_25 = 0;
					tsry_26 = 0;			
				}
				continue;		//非农集体户和农业集体户不做控制
			}
			//alert(ruralmeddata.itemAt(i).get('eaz088'));
			if(ruralmeddata.itemAt(i).get('eaz088') != null && ruralmeddata.itemAt(i).get('eaz088') != "" && ruralmeddata.itemAt(i).get('eaz088') != eaz088){
				//alert("户号为"+eaz088+"-"+eaz090_0+"-"+"-"+eaz090_25+"-"+"-"+eaz090_26+"-");
				//if(eaz088=='033016397'){
				//	alert(ruralmeddata.itemAt(i).get('eaz088') +eaz088)
				//}
				//if(ruralmeddata.itemAt(i).get('eaz088')=='033016755'){
				//	alert(ruralmeddata.itemAt(i).get('eaz088') +eaz088)
				//}
				if((eaz090_0 + eaz090_25 + eaz090_26) > 1){
					alert("户号为"+eaz088+"的人员参保不一致");
					return false;
				}
				if((tsry_0 + tsry_25 + tsry_26) > 1){
					alert("户号为"+eaz088+"的特殊人员参保不一致");
					return false;
				}
				if((eaz090_25 != 0 || eaz090_26 != 0) && (tsry_25 != 0 || tsry_26 != 0)){	
				//同一户普通人员参保,特殊人员也参保,参保类型要一致
					if(eaz090_25 != tsry_25 || eaz090_26 != tsry_26){
						alert("户号为"+eaz088+"的特殊人员和普通人员大小额参保不一致");
						return false;
					}
				}
				eaz088 = ruralmeddata.itemAt(i).get('eaz088');
				eaz090_0 = 0;	//重新置0
				eaz090_25 = 0;
				eaz090_26 = 0;
				tsry_0 = 0;	//重新置0
				tsry_25 = 0;
				tsry_26 = 0;
				i--;
			}else{
				//alert(eaz088);
				//if(ruralmeddata.itemAt(i).get('remark') != null && ruralmeddata.itemAt(i).get('remark') != ""){
				//	continue;	//特殊人员可以不做控制
				//}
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
						//eaz090_0 = 1;
						//if(ruralmeddata.itemAt(i).get('eaz088') == '1011290'){
						//	alert("1"+ruralmeddata.itemAt(i).get('eac099')+"1");
						//}
						if(ruralmeddata.itemAt(i).get('eac099') == null || ruralmeddata.itemAt(i).get('eac099') == ""){
							eaz090_0 = 1;
						//	alert(ruralmeddata.itemAt(i).get('aac003') + "不参保请输入不参保原因");	//不参保人员需输入不参保原因
						//	return false;
						}
						//else 
						//	eaz090_1 = 0;
						//if(ruralmeddata.itemAt(i).get('eac099') == "1"){
						//	if(ruralmeddata.itemAt(i).get('eac093') != "1"){	//如果选择的是城保已参加需校验是否属实
						//		alert("第" + (i+1) + "行:" + ruralmeddata.itemAt(i).get('aac003') + "未参加城保");	
						//		return false;
						//	}
						//}
					}
					else if(ruralmeddata.itemAt(i).get('eaz090') == "25"){
						//alert(ruralmeddata.itemAt(i).get('aac003'));
						eaz090_25 = 1;
					}
					else{
						//alert(ruralmeddata.itemAt(i).get('aac003'));
						eaz090_26 = 1;
					}
				}
			}
		}
		
		if((eaz090_0 + eaz090_25 + eaz090_26) > 1){		//对最后一户进行校验
			alert("户号为"+eaz088+"的人员参保不一致");
			return false;
		}
		if((tsry_0 + tsry_25 + tsry_26) > 1){
			alert("户号为"+eaz088+"的特殊人员参保不一致");
			return false;
		}
		if((eaz090_25 != 0 || eaz090_26 != 0) && (tsry_25 != 0 || tsry_26 != 0)){	
			//同一户普通人员参保,特殊人员也参保,参保类型要一致
			if(eaz090_25 != tsry_25 || eaz090_26 != tsry_26){
				alert("户号为"+eaz088+"的特殊人员和普通人员大小额参保不一致");
				return false;
			}
		}
		return true;
	}

	
	//保存参保信息
	function Save(){
		odin.ext.getCmp('ruralmedlist').stopEditing();
		var flag = check();
		if(flag == true){
			odin.getGridJsonData("ruralmedlist");
			odin.submit(document.ruralmedinsregForm, saveSucc, null);
		}
	}
	
	function saveSucc(){
		alert("保存成功！");
		//odin.reset();
		Ext.getCmp("ruralmedlist").store.removeAll();
		Search();
	}
	
	//过滤街村委会
	function filterEaz076(){
		var eab009 = document.all.eab009.value;
		odin.loadDataForSelectStore('eaz076','EAZ076',eab009, null);
		odin.setSelectValue('eaz076','');
	}
	
	//过滤街路巷
	function filterEaz077(){
		var eaz076 = document.all.eaz076.value;
		if(eaz076 == null){
			alert("请选择街村委会");
		}
		else{
			var aae001 = document.all.aae001.value;
			getEaz077(eaz076,aae001, getEaz077Succ, null);
		}
	}
	
	function getEaz077Succ(response){
		odin.reSetSelectData('eaz077', response.data);
		odin.setSelectValue('eaz077', response.data[0].key);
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
			if(ruralmedlistStore.getAt(i).get('remark') == null || ruralmedlistStore.getAt(i).get('remark') == ""){
				ruralmedlistStore.getAt(i).set('eaz090', eaz090);
			}
		}
	}
	
	function query(){
		Search();
	}
	
	function save(){
		Save();
	}
	function clear(){
		odin.reset();
	}
	function compute(){}
	
	
  	function change(e){
        var grid = e.grid;
        //var record = e.record;
        var field = e.field;
        //var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
       	// var column = e.column;
        //var cancel = e.cancel;
      	var sel_data;
		if (odin.cueSelectArrayData.length > 0) {
			eval("window." + field + "_select = odin.cueSelectArrayData; ");
		}
        if(eval("window."+field+"_select")){
            sel_data  = eval(field+"_select");
            for(i=0;i<sel_data.length;i++){
                if(sel_data[i][1] == value){
                    grid.store.getAt(row).set(field,sel_data[i][0]);
                }
            }
        }
        var rowData = grid.store.getAt(row);
        var eac099 = rowData.get('eac099');
        if(field == 'eac099'){
        	if(eac099 != null && eac099 != ""){
        		grid.store.getAt(row).set('eaz090', "0");
        	}
        } 		
  	}
  	

	function Check(){
		odin.ext.getCmp('ruralmedlist').stopEditing();
		var flag = check();
		if(flag == true){
			alert("校验通过!");
		}
	}  	

